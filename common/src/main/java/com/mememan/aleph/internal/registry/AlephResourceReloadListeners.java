package com.mememan.aleph.internal.registry;

import com.google.gson.JsonElement;
import com.mememan.aleph.AlephConstants;
import com.mememan.aleph.ars.parsing.impl.model.geckolib.GeckolibModelInfo;
import com.mememan.aleph.internal.data.base.ArsCodecResourceReloadListener;
import com.mememan.nexus.platform.NexusServices;
import com.mememan.nexus.resource.config.ResourceReloadListenerConfig;
import com.mememan.nexus.resource.reload_listeners.DefaultedCodecResourceReloadListener;
import com.mojang.serialization.Codec;
import net.minecraft.nbt.Tag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.PackType;
import net.minecraft.server.packs.resources.PreparableReloadListener;

import java.util.Map;
import java.util.function.BiConsumer;
import java.util.function.Function;

public final class AlephResourceReloadListeners {

    // Animations
   // public static final DefaultedCodecResourceReloadListener<GeckolibAnimationInfo> GECKOLIB_ANIM_INFO = registerDefaultReloadListener(CAConstants.prefix("geckolib_anim_info"), new DefaultedCodecResourceReloadListener<>(AlephConstants.prefix("animations/geckolib"), GeckolibAnimationInfo.CODEC));
    public static final ArsCodecResourceReloadListener<GeckolibModelInfo, Tag, JsonElement> GECKOLIB_ANIM_INFO = registerReloadListener(
            AlephConstants.prefix("geckolib_anim_info"),
            ArsCodecResourceReloadListener.forJsons("aleph/models/geckolib", null)
    );

    // Models



    private static <PRL extends PreparableReloadListener> PRL registerReloadListener(ResourceLocation listenerId, PRL listener, ResourceReloadListenerConfig<PRL> config) {
        return NexusServices.REGISTRAR.registerReloadListener(listenerId, listener, config);
    }

    private static <PRL extends PreparableReloadListener> PRL registerReloadListener(ResourceLocation listenerId, PRL listener) {
        return registerReloadListener(listenerId, listener, null);
    }

    private static <PRL extends PreparableReloadListener> PRL registerSidedReloadListener(ResourceLocation listenerId, PRL listener, Function<PRL, Map<ResourceLocation, ?>> dataMapGetter, Function<PRL, Codec<?>> dataCodecMapper, BiConsumer<PRL, Map<ResourceLocation, ?>> resourceSyncOperation) {
        return NexusServices.REGISTRAR.registerSyncableReloadListener(listenerId, listener, dataMapGetter, dataCodecMapper, resourceSyncOperation);
    }

    private static <T> DefaultedCodecResourceReloadListener<T> registerDefaultReloadListener(ResourceLocation listenerId, DefaultedCodecResourceReloadListener<T> listener) {
        return registerReloadListener(listenerId, listener, ResourceReloadListenerConfig.createForDefaultable(PackType.SERVER_DATA, true));
    }

    private static <PRL extends PreparableReloadListener> PRL registerServerReloadListener(ResourceLocation listenerId, PRL listener) {
        return NexusServices.REGISTRAR.registerServerReloadListener(listenerId, listener);
    }

    private static <PRL extends PreparableReloadListener> PRL registerClientReloadListener(ResourceLocation listenerId, PRL listener) {
        return NexusServices.REGISTRAR.registerClientReloadListener(listenerId, listener);
    }
}
