package com.mememan.aleph.faal.animatable;

import com.mememan.aleph.ars.parsing.base.animation.AnimationInfo;
import com.mememan.aleph.ars.parsing.base.model.ModelInfo;

public interface AnimatableProvider {

    ModelInfo getModelInfo();

    AnimationInfo getAnimationInfo();
}
