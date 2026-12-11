package com.mememan.aleph.ars.processing.base.model;

import org.jetbrains.annotations.Nullable;

import java.util.NoSuchElementException;

public class UnknownSlotException extends NoSuchElementException {
    @Nullable
    private final Object targetSlotId;

    public UnknownSlotException(@Nullable Object targetSlotId) {
        super(String.format("Attempted to resolve a slot with the ID '%s', but no such slot exists in the target model!", targetSlotId));

        this.targetSlotId = targetSlotId;
    }

    @Nullable
    public Object getTargetSlotId() {
        return targetSlotId;
    }
}
