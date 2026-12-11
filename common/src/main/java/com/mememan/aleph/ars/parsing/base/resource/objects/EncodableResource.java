package com.mememan.aleph.ars.parsing.base.resource.objects;

import com.mememan.aleph.ars.parsing.base.resource.ops.ArsEncoder;
import org.jetbrains.annotations.NotNull;

public interface EncodableResource<T> extends ArsResource {

    @NotNull
    T info();

    @NotNull
    ArsEncoder<T> encoder();

    default byte[] encode() {
        return encoder().encode(info());
    }
}
