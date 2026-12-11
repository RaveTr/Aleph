package com.mememan.aleph.ars.processing.impl.model.generic;

import com.mememan.aleph.ars.processing.base.model.SlotTransform;
import org.joml.Quaterniondc;
import org.joml.Vector3dc;

public interface TRSTransform<TRST extends TRSTransform<TRST>> extends SlotTransform<TRST> {

    Vector3dc translation();

    Quaterniondc rotation();

    Vector3dc scale();
}
