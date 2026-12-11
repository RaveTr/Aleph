package com.mememan.aleph.ars;

import com.mememan.aleph.ars.parsing.base.resource.objects.LoadedResource;
import com.mememan.aleph.ars.parsing.base.resource.objects.QualifiedResource;
import com.mememan.aleph.internal.data.base.ArsResourceReloadListener;
import net.minecraft.resources.ResourceLocation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.Map;

/**
 * Core pipeline {@code class} for the Animation Resolver System (ARS) component of Aleph.
 * <h3>Animation Resolver System: Briefing:tm:</h3>
 * ARS is the parsing, baking, and processing subsystem/layer of Aleph.
 * <br></br>
 * <b>TL;DR</b> Exposes different calls to allow end-developers to query whatever data they'd like to get, and internally
 * handles updates and other miscellaneous hook-related functionality (e.g. interruptions and shutdowns) in accordance
 * to ARS' responsibilities.
 *
 * @see TODO Aleph wiki page link to ARS here whenever I get around to it
 */
public final class AnimationResolverSystem {

    private AnimationResolverSystem() {

    }

    @Nullable
    public static <T, QR extends QualifiedResource<T>> LoadedResource<T> resolveResource(ArsResourceReloadListener<T, QR> targetListener, ResourceLocation targetResourceId) {
        return resolveResources(targetListener).get(targetResourceId);
    }

    @NotNull
    public static <T, QR extends QualifiedResource<T>> Map<ResourceLocation, LoadedResource<T>> resolveResources(ArsResourceReloadListener<T, QR> targetListener) {
        Map<ResourceLocation, LoadedResource<T>> mappedResources = targetListener.getMappedResources();

        return mappedResources == null ? Map.of() : mappedResources;
    }
}
