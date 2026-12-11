package com.mememan.aleph.ars.processing.impl.model.generic;

import com.mememan.aleph.ars.processing.base.model.SlotTransform;
import org.joml.Quaterniond;
import org.joml.Quaterniondc;
import org.joml.Vector3d;
import org.joml.Vector3dc;

public record BoneTransform(Vector3dc translation, Quaterniondc rotation, Vector3dc scale) implements SlotTransform<BoneTransform> {
    public static final BoneTransform IDENTITY = new BoneTransform(new Vector3d(), new Quaterniond().identity(), new Vector3d());

    @Override
    public BoneTransform identity() {
        return IDENTITY;
    }

    @Override
    public BoneTransform invert() {
        return null;
    }

    @Override
    public BoneTransform compose(BoneTransform other) {
        return null;
    }

    @Override
    public BoneTransform blend(BoneTransform other, double blendAlpha) {
        return null;
    }
}
