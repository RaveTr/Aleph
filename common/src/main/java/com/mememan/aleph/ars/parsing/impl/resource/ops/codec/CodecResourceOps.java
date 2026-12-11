package com.mememan.aleph.ars.parsing.impl.resource.ops.codec;

import com.google.gson.JsonElement;
import com.mememan.aleph.ars.parsing.base.resource.objects.ResourceSource;
import com.mememan.aleph.ars.parsing.base.resource.ops.ResourceOps;
import com.mojang.serialization.Codec;
import net.minecraft.nbt.Tag;
import net.minecraft.network.FriendlyByteBuf;
import org.jetbrains.annotations.NotNull;

public record CodecResourceOps<T, FN, FS>(@NotNull CodecEncoder<T, FS> encoder, @NotNull CodecDecoder<T, FS> decoder, @NotNull CodecSyncSerDes<T, FN> syncCodec) implements ResourceOps<T> {

    public CodecResourceOps(@NotNull Codec<T> codec, @NotNull CodecIntermediary<FS> intermediary, @NotNull CodecFormat<FN> syncFormat) {
        this(
                new CodecEncoder<>(codec, intermediary),
                new CodecDecoder<>(codec, intermediary),
                new CodecSyncSerDes<>(codec, syncFormat)
        );
    }

    @Override
    public T decode(@NotNull ResourceSource source) {
        return decoder.decode(source);
    }

    @Override
    public byte[] encode(T info) {
        return encoder.encode(info);
    }

    @Override
    public void write(FriendlyByteBuf buf, T info) {
        syncCodec.write(buf, info);
    }

    @Override
    public T read(FriendlyByteBuf buf) {
        return syncCodec.read(buf);
    }

    @NotNull
    public Codec<T> codec() {
        return encoder.codec();
    }

    public boolean isHomogenous() {
        return encoder.codec() == decoder.codec() && encoder.codec() == syncCodec.codec();
    }

    @NotNull
    public static <T> CodecResourceOps<T, Tag, JsonElement> standardJsonCodecOps(@NotNull Codec<T> codec) {
        return withStandardSyncCodec(codec, JsonCodecIntermediary.INSTANCE);
    }

    @NotNull
    public static <T, FS> CodecResourceOps<T, Tag, FS> withStandardSyncCodec(@NotNull Codec<T> codec, @NotNull CodecIntermediary<FS> intermediary) {
        return new CodecResourceOps<>(codec, intermediary, NbtCodecFormat.INSTANCE);
    }
}
