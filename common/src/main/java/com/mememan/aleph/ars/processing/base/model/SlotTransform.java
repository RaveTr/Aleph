package com.mememan.aleph.ars.processing.base.model;

public interface SlotTransform<T extends SlotTransform<T>> {

    T identity();
    T invert();
    T compose(T other);
    T blend(T other, double blendAlpha);

}