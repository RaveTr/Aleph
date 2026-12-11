package com.mememan.aleph.ars.parsing.base.resource.ops;

@FunctionalInterface
public interface ArsEncoder<T> {

    byte[] encode(T info);
}
