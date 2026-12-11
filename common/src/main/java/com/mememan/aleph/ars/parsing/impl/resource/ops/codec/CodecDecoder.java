package com.mememan.aleph.ars.parsing.impl.resource.ops.codec;

import com.mememan.aleph.ars.parsing.base.resource.objects.ResourceSource;
import com.mememan.aleph.ars.parsing.base.resource.ops.ArsDecoder;
import com.mojang.serialization.Codec;
import io.netty.handler.codec.DecoderException;
import org.jetbrains.annotations.NotNull;

public record CodecDecoder<T, F>(@NotNull Codec<T> codec, @NotNull CodecIntermediary<F> intermediary) implements ArsDecoder<T> {

    @Override
    public T decode(@NotNull ResourceSource source) {
        return codec.parse(intermediary.codecOps(), intermediary.intermediaryFromResource(source))
                .resultOrPartial("Failed to decode codec-based resource from acquired intermediary info with error: "::concat)
                .orElseThrow(() -> new DecoderException(String.format("Failed to fully parse codec-based resource with ID '%s'", source.id())));
    }
}
