package com.mememan.aleph.ars.parsing.base.resource.objects;

import com.mememan.aleph.ars.parsing.base.resource.ops.ArsDecoder;
import org.jetbrains.annotations.NotNull;

public interface ParseableResource<T> extends ResourceSource {

    @NotNull
    ArsDecoder<T> decoder();

    default T parseInfo() {
        return decoder().decode(this);
    }
}
