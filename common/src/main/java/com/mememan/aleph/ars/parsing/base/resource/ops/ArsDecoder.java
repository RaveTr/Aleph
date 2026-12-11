package com.mememan.aleph.ars.parsing.base.resource.ops;

import com.mememan.aleph.ars.parsing.base.resource.objects.ResourceSource;
import org.jetbrains.annotations.NotNull;

@FunctionalInterface
public interface ArsDecoder<T> {

    T decode(@NotNull ResourceSource source);
}
