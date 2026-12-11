package com.mememan.aleph.internal.network.packets.s2c;

import com.mememan.aleph.AlephConstants;
import com.mememan.aleph.ars.parsing.base.resource.objects.LoadedResource;
import com.mememan.aleph.ars.parsing.base.resource.ops.ResourceOps;
import com.mememan.aleph.internal.data.base.ArsResourceReloadListener;
import com.mememan.nexus.network.PacketContext;
import com.mememan.nexus.platform.NexusServices;
import io.netty.handler.codec.DecoderException;
import it.unimi.dsi.fastutil.Pair;
import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import it.unimi.dsi.fastutil.ints.Int2ObjectMaps;
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.objects.Object2ObjectMap;
import it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.resources.ResourceLocation;

import java.util.Map;
import java.util.Optional;
import java.util.function.Function;

public record ArsResourceChunkSyncPacket<T>(ResourceLocation listenerId, int chunkIdx, boolean isTerminalChunk, Map<ResourceLocation, LoadedResource<T>> chunkToSync) {
    private static final Int2ObjectMap<Map<ResourceLocation, LoadedResource<?>>> CLIENT_CHUNK_DATA_STORE = Int2ObjectMaps.synchronize(new Int2ObjectOpenHashMap<>()); // Cuz Fabric loves being quirky n different by running its stuff on the netty thread instead of the main thread at the target side (bruh)

    public static <T> ArsResourceChunkSyncPacket<T> decode(FriendlyByteBuf buf) {
        ResourceLocation targetListenerId = buf.readResourceLocation();
        int chunkIdx = buf.readVarInt();
        boolean isTerminalChunk = buf.readBoolean();
        int mapSize = buf.readVarInt();

        Map<ResourceLocation, LoadedResource<T>> decodedChunk = new Object2ObjectOpenHashMap<>(mapSize);
        Function<ResourceLocation, ResourceOps<T>> opsByResourceId = Optional.ofNullable(NexusServices.REGISTRAR.getMappedResourceReloadListeners()
                        .getOrDefault(targetListenerId, Pair.of(null, null)).left())
                .filter(prl -> prl instanceof ArsResourceReloadListener<?, ?>)
                .map(prl -> ((ArsResourceReloadListener<T, ?>) prl).getResourceOpsFactory())
                .orElseThrow(() -> new DecoderException(String.format("Failed to find ResourceOps factory for reload listener with id: %s", targetListenerId)));

        for (int curIdx = 0; curIdx < mapSize; curIdx++) {
            ResourceLocation curResourceId = buf.readResourceLocation();
            ResourceOps<T> opsForResource = opsByResourceId.apply(curResourceId); // TODO Maybe wrap this in a try-catch for fancier exception logging(?)
            T decodedResource;

            try {
                decodedResource = opsForResource.read(buf);
            } catch (Exception e) {
                AlephConstants.LOGGER.error("Failed to read resource '{}' from FriendlyByteBuf in chunk index {} with exception:", curResourceId, chunkIdx, e);
                continue;
            }

            decodedChunk.put(curResourceId, opsForResource.load(curResourceId, decodedResource));
        }

        return new ArsResourceChunkSyncPacket<>(targetListenerId, chunkIdx, isTerminalChunk, decodedChunk);
    }

    public void encode(FriendlyByteBuf buf) {
        buf.writeResourceLocation(listenerId);
        buf.writeVarInt(chunkIdx);
        buf.writeBoolean(isTerminalChunk);

        buf.writeVarInt(chunkToSync.size());

        for (Map.Entry<ResourceLocation, LoadedResource<T>> curEntry : chunkToSync.entrySet()) { // We could technically js writeMap/readMap, but then we'd have to add helpers to retrieve corresponding resource IDs among other things (BOAW ahh approach)
            buf.writeResourceLocation(curEntry.getKey());

            LoadedResource<T> curResource = curEntry.getValue();

            curResource.ops().write(buf, curResource.info());
        }
    }

    public PacketContext handle() {
        return (ownerPlayer, curLevel, curConnection, curSide) -> {
            ArsResourceReloadListener<T, ?> targetReloadListener = (ArsResourceReloadListener<T, ?>) Optional.ofNullable(NexusServices.REGISTRAR.getMappedResourceReloadListeners()
                            .getOrDefault(listenerId, Pair.of(null, null)).left())
                    .filter(prl -> prl instanceof ArsResourceReloadListener<?, ?>)
                    .orElse(null);

            if (targetReloadListener == null) throw new NullPointerException(String.format("Somehow failed to find ArsResourceReloadListener with id '%s' post-decode", listenerId));

            try {
                if (chunkToSync.isEmpty()) AlephConstants.LOGGER.warn("Resource chunk with index {} (from listener of id: {}) was empty.", chunkIdx, listenerId);
                else CLIENT_CHUNK_DATA_STORE
                        .computeIfAbsent(chunkIdx, k -> new Object2ObjectOpenHashMap<>())
                        .putAll(chunkToSync);
            } catch (Throwable t) {
                AlephConstants.LOGGER.warn("Failed to enqueue datapack chunk with index {} (from listener of id: {}) on client for syncing, but an exception/error was caught (see stacktrace below). Chunk may be partially or completely unsynced.", chunkIdx, listenerId, t);
            }

            if (isTerminalChunk) {
                try {
                    Object2ObjectMap<ResourceLocation, LoadedResource<T>> finalizedResources = new Object2ObjectOpenHashMap<>(CLIENT_CHUNK_DATA_STORE.values().stream().mapToInt(Map::size).sum());

                    for (Int2ObjectMap.Entry<Map<ResourceLocation, LoadedResource<?>>> curChunk : CLIENT_CHUNK_DATA_STORE.int2ObjectEntrySet()) {
                        try {
                            finalizedResources.putAll((Map<? extends ResourceLocation, ? extends LoadedResource<T>>) curChunk.getValue());
                        } catch (Exception e) {
                            AlephConstants.LOGGER.error("Failed to apply synced chunk (with index: {}): {}", curChunk.getIntKey(), curChunk.getValue(), e);
                        }
                    }

                    targetReloadListener.applySyncedData(finalizedResources);
                } finally {
                    CLIENT_CHUNK_DATA_STORE.clear();
                }
            }
        };
    }
}
