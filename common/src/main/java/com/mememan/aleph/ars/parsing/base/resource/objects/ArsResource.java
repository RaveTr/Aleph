package com.mememan.aleph.ars.parsing.base.resource.objects;

import net.minecraft.resources.ResourceLocation;
import org.jetbrains.annotations.NotNull;

/**
 * Base {@code interface} representing some resolvable resource in ARS by its ID, which is essentially just the full
 * path to the actual asset.
 *
 * @implSpec All extensions/implementations of this {@code interface} shall adhere to the following conventions for
 * consistency:
 * <ul>
 *     <li><b>Immutability:</b> An {@code ArsResource} must be immutable, as it's meant to
 *     represent a functional wrapper around an actual resource asset.</li>
 *     <li><b>Operability:</b> An {@code ArsResource} should compose relevant resource ops (see references below)
 *     and use those to produce relevant outputs with the ops acting as functions of it as appropriate.</li>
 * </ul>
 *
 * @see TODO Link to relevant ARS wiki page here
 * @see com.mememan.aleph.ars.parsing.base.resource.ops
 */
@FunctionalInterface
public interface ArsResource {

    @NotNull
    ResourceLocation id();
}
