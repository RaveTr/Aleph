package com.mememan.aleph.ars.parsing.impl.resource.ops.codec;

import com.mememan.aleph.ars.parsing.base.resource.ops.ArsSyncSerDes;
import com.mojang.serialization.Codec;
import io.netty.handler.codec.DecoderException;
import net.minecraft.nbt.Tag;
import net.minecraft.network.FriendlyByteBuf;
import org.jetbrains.annotations.NotNull;

public record CodecSyncSerDes<T, F>(@NotNull Codec<T> codec, @NotNull CodecFormat<F> codecFormat) implements ArsSyncSerDes<T> {

    @Override
    public void write(FriendlyByteBuf buf, T info) {
        codec.encodeStart(codecFormat.codecOps(), info)
                .resultOrPartial("Failed to encode codec-based resource with error: "::concat)
                .ifPresent(encodedInfo -> codecFormat.write(buf, encodedInfo));
    }

    @Override
    public T read(FriendlyByteBuf buf) {
        F encodedInfo = codecFormat.read(buf);

        return codec.parse(codecFormat.codecOps(), encodedInfo)
                .resultOrPartial("Failed to parse encoded codec-based resource from FriendlyByteBuf with error: "::concat)
                .orElseThrow(() -> new DecoderException("Somehow failed to completely parse codec-based resource from FriendlyByteBuf"));
    }

    public static <T> CodecSyncSerDes<T, Tag> standardSyncCodec(@NotNull Codec<T> codec) {
        return new CodecSyncSerDes<>(codec, NbtCodecFormat.INSTANCE);
    }
}
