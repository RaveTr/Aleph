package com.mememan.aleph.internal.data.base;

import com.google.gson.JsonElement;
import com.mememan.aleph.ars.parsing.base.resource.ops.ResourceOps;
import com.mememan.aleph.ars.parsing.impl.resource.objects.codec.CodecResource;
import com.mememan.aleph.ars.parsing.impl.resource.ops.codec.CodecResourceOps;
import com.mememan.aleph.util.MiscUtil;
import com.mojang.serialization.Codec;
import net.minecraft.nbt.Tag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.resources.Resource;
import org.jetbrains.annotations.NotNull;

import java.util.function.BiFunction;
import java.util.function.Function;
import java.util.function.Predicate;

public class ArsCodecResourceReloadListener<T, FN, FS> extends ArsResourceReloadListener<T, CodecResource<T, FN, FS>> {


    public ArsCodecResourceReloadListener(@NotNull String gameRelPath, @NotNull BiFunction<ResourceLocation, Resource, CodecResource<T, FN, FS>> qualifiedResourceFactory, @NotNull Function<ResourceLocation, ResourceOps<T>> resourceOpsFactory, @NotNull Predicate<ResourceLocation> fileIdFilter) {
        super(gameRelPath, qualifiedResourceFactory, resourceOpsFactory, fileIdFilter);
    }

    public ArsCodecResourceReloadListener(@NotNull String gameRelPath, @NotNull BiFunction<ResourceLocation, Resource, CodecResource<T, FN, FS>> qualifiedResourceFactory, @NotNull Function<ResourceLocation, ResourceOps<T>> resourceOpsFactory, String... validFileExtensions) {
        super(gameRelPath, qualifiedResourceFactory, resourceOpsFactory, validFileExtensions);
    }

    public ArsCodecResourceReloadListener(@NotNull String gameRelPath, @NotNull CodecResourceOps<T, FN, FS> codecOps, String... validFileExtensions) {
        this(gameRelPath, (id, targetResource) -> new CodecResource<>(id, targetResource, codecOps), id -> codecOps, validFileExtensions);
    }

    public static <T> ArsCodecResourceReloadListener<T, Tag, JsonElement> forJsons(@NotNull String gameRelPath, @NotNull Codec<T> codec, String... validPrefixExtensions) {
        CodecResourceOps<T, Tag, JsonElement> resourceOps = CodecResourceOps.standardJsonCodecOps(codec);

        return new ArsCodecResourceReloadListener<>(
                gameRelPath,
                resourceOps,
                MiscUtil.modifyAll(validPrefixExtensions, ext -> ext.concat(".json"))
        );
    }
}
