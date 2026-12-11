package com.mememan.aleph.ars.parsing.base.resource.ops;

import io.netty.buffer.Unpooled;
import it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.resources.ResourceLocation;
import org.jetbrains.annotations.NotNull;

import java.util.List;
import java.util.Map;

public interface ArsSyncSerDes<T> {

    void write(FriendlyByteBuf buf, T info);

    T read(FriendlyByteBuf buf);

    default void writeAll(@NotNull FriendlyByteBuf buf, @NotNull Map<ResourceLocation, T> entries) {
        buf.writeMap(entries, FriendlyByteBuf::writeResourceLocation, this::write);
    }

    default @NotNull Map<ResourceLocation, T> readAll(@NotNull FriendlyByteBuf buf) {
        return buf.readMap(Object2ObjectOpenHashMap::new, FriendlyByteBuf::readResourceLocation, this::read);
    }

    default @NotNull List<Map<ResourceLocation, T>> chunk(@NotNull Map<ResourceLocation, T> entries, int maxChunkBytes) {
        List<Map<ResourceLocation, T>> chunks = new ObjectArrayList<>();
        Map<ResourceLocation, T> curEntries = new Object2ObjectOpenHashMap<>();
        FriendlyByteBuf scratch = new FriendlyByteBuf(Unpooled.buffer());
        int curBytes = 0;

        for (Map.Entry<ResourceLocation, T> entry : entries.entrySet()) {
            scratch.clear();
            scratch.writeResourceLocation(entry.getKey());

            write(scratch, entry.getValue());

            int entryBytes = scratch.readableBytes();

            if (!curEntries.isEmpty() && curBytes + entryBytes > maxChunkBytes) {
                chunks.add(curEntries);
                curEntries = new Object2ObjectOpenHashMap<>();
                curBytes = 0;
            }

            curEntries.put(entry.getKey(), entry.getValue());
            curBytes += entryBytes;
        }

        if (!curEntries.isEmpty()) chunks.add(curEntries);

        return chunks;
    }
}
