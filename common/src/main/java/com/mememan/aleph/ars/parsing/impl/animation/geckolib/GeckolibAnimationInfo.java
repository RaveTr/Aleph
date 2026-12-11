package com.mememan.aleph.ars.parsing.impl.animation.geckolib;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;

public record GeckolibAnimationInfo() {
    public static final Codec<GeckolibAnimationInfo> CODEC = RecordCodecBuilder.create(null);
}
