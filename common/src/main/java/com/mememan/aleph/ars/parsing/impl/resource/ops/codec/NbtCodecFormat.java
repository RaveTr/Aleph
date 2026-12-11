package com.mememan.aleph.ars.parsing.impl.resource.ops.codec;

import com.mememan.aleph.AlephConstants;
import com.mojang.serialization.DynamicOps;
import io.netty.handler.codec.EncoderException;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.NbtOps;
import net.minecraft.nbt.Tag;
import net.minecraft.network.FriendlyByteBuf;
import org.jetbrains.annotations.NotNull;

public class NbtCodecFormat implements CodecFormat<Tag> {
    public static final NbtCodecFormat INSTANCE = new NbtCodecFormat();

    private NbtCodecFormat() {
    }

    @Override
    public @NotNull DynamicOps<Tag> codecOps() {
        return NbtOps.INSTANCE;
    }

    @Override
    public void write(FriendlyByteBuf buf, Tag value) {
        if (!(value instanceof CompoundTag compoundTag)) {
            AlephConstants.LOGGER.warn("Attempted to write invalid Tag to FriendlyByteBuf (value was {}), but the Tag itself must at least be a CompoundTag. Skipping...", value == null ? "null" : "an instance of " + value.getClass().getName());
            return;
        }

        buf.writeNbt(compoundTag);
    }

    @Override
    public Tag read(FriendlyByteBuf buf) {
        try {
            return buf.readAnySizeNbt();
        } catch (Throwable e) {
            throw new EncoderException("Failed to read inbound Codec CompoundTag with the following exception:", e);
        }
    }
}
