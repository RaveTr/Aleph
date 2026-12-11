package com.mememan.aleph.ars.parsing.impl.resource.ops.codec;

import com.mememan.aleph.ars.parsing.base.resource.ops.ArsEncoder;
import com.mojang.serialization.Codec;
import io.netty.handler.codec.EncoderException;
import org.jetbrains.annotations.NotNull;

public record CodecEncoder<T, F>(@NotNull Codec<T> codec, @NotNull CodecIntermediary<F> intermediary) implements ArsEncoder<T> {

    @Override
    public byte[] encode(T info) {
        return intermediary.encode(
                codec.encodeStart(intermediary.codecOps(), info)
                        .resultOrPartial("Failed to encode codec-based resource info to intermediary info with error: "::concat)
                        .orElseThrow(() -> new EncoderException(String.format("Failed to fully encode codec-based resource's info into an array of bytes, provided object: %s", info)))
        );
    }
}
