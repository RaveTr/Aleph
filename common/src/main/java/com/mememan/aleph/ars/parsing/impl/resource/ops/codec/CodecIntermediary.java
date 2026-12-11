package com.mememan.aleph.ars.parsing.impl.resource.ops.codec;

import com.mememan.aleph.ars.parsing.base.resource.objects.ResourceSource;
import com.mojang.serialization.DynamicOps;
import org.jetbrains.annotations.NotNull;

public interface CodecIntermediary<F> {

    @NotNull
    DynamicOps<F> codecOps();

    F intermediaryFromResource(@NotNull ResourceSource source);

    byte[] encode(F intermediaryInfo);
}
