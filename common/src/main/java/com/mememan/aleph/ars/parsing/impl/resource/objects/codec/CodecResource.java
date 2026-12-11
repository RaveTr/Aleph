package com.mememan.aleph.ars.parsing.impl.resource.objects.codec;

import com.mememan.aleph.ars.parsing.base.resource.objects.QualifiedResource;
import com.mememan.aleph.ars.parsing.base.resource.ops.ResourceOps;
import com.mememan.aleph.ars.parsing.impl.resource.ops.codec.CodecResourceOps;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.resources.IoSupplier;
import net.minecraft.server.packs.resources.Resource;
import org.jetbrains.annotations.NotNull;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;

public record CodecResource<T, FN, FS>(ResourceLocation id, IoSupplier<InputStream> rawData, CodecResourceOps<T, FN, FS> codecOps) implements QualifiedResource<T> {

    public CodecResource(ResourceLocation id, Resource targetResource, CodecResourceOps<T, FN, FS> codecOps) {
        this(
                id,
                targetResource::open,
                codecOps
        );
    }

    public CodecResource(ResourceLocation id, String rawDataAsText, CodecResourceOps<T, FN, FS> codecOps) {
        this(
                id,
                () -> new ByteArrayInputStream(rawDataAsText.getBytes(StandardCharsets.UTF_8)),
                codecOps
        );
    }

    @Override
    public @NotNull ResourceOps<T> ops() {
        return codecOps;
    }

    @Override
    public @NotNull InputStream open() throws IOException {
        return rawData.get();
    }
}
