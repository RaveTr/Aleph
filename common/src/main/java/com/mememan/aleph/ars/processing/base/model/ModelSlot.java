package com.mememan.aleph.ars.processing.base.model;

import com.mememan.aleph.ars.AnimationResolverSystem;
import org.jetbrains.annotations.Nullable;

import java.util.Optional;

/**
 * Core {@code interface} representing the fundamental unit comprising a {@link Model}.
 * <br></br>
 *
 *
 * @param <ID>
 * @param <ST>
 *
 * @see AnimationResolverSystem
 */
public interface ModelSlot<ID, ST extends SlotTransform<ST>> {

    ID getId();

    ST getDefaultTransform();

    @Nullable
    ID getParentId();

    int getLevel();

    default Optional<ID> getOptionalParentId() {
        return Optional.ofNullable(getParentId());
    }
}
