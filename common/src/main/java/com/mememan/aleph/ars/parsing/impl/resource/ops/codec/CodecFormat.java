package com.mememan.aleph.ars.parsing.impl.resource.ops.codec;

import com.mojang.serialization.DynamicOps;
import net.minecraft.network.FriendlyByteBuf;
import org.jetbrains.annotations.NotNull;

public interface CodecFormat<F> {

    @NotNull
    DynamicOps<F> codecOps();

    void write(FriendlyByteBuf buf, F value);

    F read(FriendlyByteBuf buf);
}
