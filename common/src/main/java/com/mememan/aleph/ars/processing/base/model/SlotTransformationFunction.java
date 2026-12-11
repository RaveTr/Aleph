package com.mememan.aleph.ars.processing.base.model;

/**
 * Functional {@code interface} representing the STF (Slot Transformation Function) 𝓕𓈇,Ψ(S) (see the excalidraw
 * board in {@link com.mememan.aleph.ars} for context on the chosen notation (shoutout the N23 hieroglyph char
 * for being broken when displayed here lmao)).
 * <br></br>
 * <h3>Definition</h3>
 * The STF in and of itself is the mapping function responsible for producing new local {@link SlotTransform}, given
 * a {@linkplain ModelSlot ModelSlot's} rest {@link SlotTransform}, domain of application, and input parameters
 * (more on those below).
 * <br></br>
 * The <b>domain of application</b> (otherwise known as "domain parameters", denoted by 𓈇) represents the mapping
 * instructions of the input parameters, so-to-speak. For instance, a type representing this set may contain information
 * on the units, universal format transforms, or constants pertaining to the corresponding set of input parameters.
 * <br></br>
 * The <b>input parameters</b>, as implied by the name (denoted by Ψ), represent the actual inputs to apply in
 * some fashion using the domain of application + the STF's logic. For instance, a type representing this set may
 * contain information on the translation, rotation, and scale values to apply respectively and produce the output
 * {@link SlotTransform}.
 * <br></br>
 * <h3>Axioms</h3>
 * <ul>
 *     <li><b>Totality:</b> Defined for all inputs (so no thrown exceptions, just defaults at "singularities"/undefined
 *     inputs).</li>
 *     <li><b>Determinism:</b> Depends on inputs rather than slot identity, so equal inputs
 *     produce the same output every time.</li>
 *     <li><b>Identity Idempotency:</b> There exists a set of input parameters P through which the STF just
 *     outputs its rest pose (𝓕𓈇,Ψ(S) == S, where S is the rest {@link SlotTransform} of the
 *     target {@link ModelSlot}) (well, it'd be more accurate to say "idempotency under identity parameters",
 *     but you get the point).</li>
 *     <li><b>Locality:</b> The STF of any particular {@link ModelSlot} depends only on that {@link ModelSlot}.</li>
 *     <li><b>DoF Time-Invariance:</b> The <b>domain of application</b> cannot contain information that varies
 *     across time, since that's what the input parameters are for.</li>
 * </ul>
 *
 * @implSpec Any extensions/implementors are required to adhere to the axioms defined above in the Javadoc.
 *
 * @param <ST> The {@link SlotTransform} type on which this STF operates.
 * @param <D> The type representing the <b>domain of application</b>, as defined above in the Javadoc.
 * @param <P> The type representing the <b>input parameters</b>, as defined above in the Javadoc.
 */
@FunctionalInterface
public interface SlotTransformationFunction<ST extends SlotTransform<ST>, D, P> {

    /**
     * The core Slot Transformation Function (STF), which produces a new {@link SlotTransform} adhering to the
     * STF Axioms (see this {@linkplain SlotTransformationFunction interface's Javadoc}), based on the input
     * {@code domainOfApplication} and {@code parameters}, built from the provided {@code restTransform}.
     * <br></br>
     * The STF in and of itself is conventionally <b>constructive</b>, meaning that the outputs themselves are
     * absolute and aren't incremental over time. So essentially, the composition of transforms is shifted to
     * the input parameters rather than the function itself.
     *
     * @param restTransform The {@link SlotTransform} representing the "rest" pose of some {@link ModelSlot},
     *                      to be used as the primary frame of reference for building the new {@link SlotTransform}
     *                      relative-to.
     * @param domainOfApplication The object representing the parameter-mapping instructions, or basically how to
     *                            interpret the input {@code parameters}.
     * @param parameters The actual input values with which this STF does stuff to produce the resultant
     *                   {@link SlotTransform}.
     *
     * @return A {@link SlotTransform} derived from all 3 inputs.
     *
     * @implSpec See the {@linkplain SlotTransformationFunction interface Javadoc} + the second paragraph of this
     * method's Javadoc.
     */
    ST apply(ST restTransform, D domainOfApplication, P parameters);
}