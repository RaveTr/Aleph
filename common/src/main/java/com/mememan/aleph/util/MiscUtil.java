package com.mememan.aleph.util;

import java.util.function.Function;
import java.util.function.UnaryOperator;

/**
 * Utility {@code class} holding general-use helpers and other utility methods for more everyday-esque/generic
 * applications.
 */
public final class MiscUtil {

    private MiscUtil() {
        throw new IllegalAccessError("Attempted to construct instance of Utility Class!");
    }

    /**
     * Modifies all elements of the specified {@code originalArray} in-place using {@code elementMod} with no
     * extra guards or checks.
     *
     * @param originalArray The array of some type of element to modify the contents of in-place.
     * @param elementMod The actual modifier {@link Function} (in this case, {@link UnaryOperator}).
     *
     * @return The same {@code originalArray} passed-in, with each of its elements modified using
     * {@code elementMod}.
     *
     * @param <T> Some element type.
     */
    public static <T> T[] modifyAll(T[] originalArray, UnaryOperator<T> elementMod) {
        for (int i = 0; i < originalArray.length; i++) {
            originalArray[i] = elementMod.apply(originalArray[i]);
        }

        return originalArray;
    }
}
