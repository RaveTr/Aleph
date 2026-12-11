package com.mememan.aleph.internal.data.base;

import com.mememan.aleph.ars.parsing.base.resource.objects.LoadedResource;
import com.mememan.aleph.ars.parsing.base.resource.objects.QualifiedResource;
import com.mememan.aleph.ars.parsing.base.resource.ops.ResourceOps;
import com.mememan.nexus.util.ClientUtil;
import it.unimi.dsi.fastutil.objects.Object2ObjectMap;
import it.unimi.dsi.fastutil.objects.Object2ObjectMaps;
import it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.resources.Resource;
import net.minecraft.server.packs.resources.ResourceManager;
import net.minecraft.server.packs.resources.SimplePreparableReloadListener;
import net.minecraft.util.profiling.ProfilerFiller;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.Map;
import java.util.Objects;
import java.util.function.BiFunction;
import java.util.function.Function;
import java.util.function.Predicate;

public class ArsResourceReloadListener<T, QR extends QualifiedResource<T>> extends SimplePreparableReloadListener<Map<ResourceLocation, QR>> {
    @NotNull
    protected final String gameRelPath;
    @NotNull
    protected final BiFunction<ResourceLocation, Resource, QR> qualifiedResourceFactory;
    @NotNull
    protected final Function<ResourceLocation, ResourceOps<T>> resourceOpsFactory;
    @NotNull
    protected final Predicate<ResourceLocation> fileIdFilter;
    @Nullable
    protected Object2ObjectMap<ResourceLocation, LoadedResource<T>> mappedResources;
    @Nullable
    protected Object2ObjectMap<ResourceLocation, LoadedResource<T>> mappedResourcesView;

    public ArsResourceReloadListener(@NotNull String gameRelPath, @NotNull BiFunction<ResourceLocation, Resource, QR> qualifiedResourceFactory, @NotNull Function<ResourceLocation, ResourceOps<T>> resourceOpsFactory, @NotNull Predicate<ResourceLocation> fileIdFilter) {
        this.gameRelPath = gameRelPath;
        this.qualifiedResourceFactory = qualifiedResourceFactory;
        this.resourceOpsFactory = resourceOpsFactory;
        this.fileIdFilter = fileIdFilter;
    }

    public ArsResourceReloadListener(@NotNull String gameRelPath, @NotNull BiFunction<ResourceLocation, Resource, QR> qualifiedResourceFactory, @NotNull Function<ResourceLocation, ResourceOps<T>> resourceOpsFactory, String... validFileExtensions) {
        this(gameRelPath, qualifiedResourceFactory, resourceOpsFactory, foundRl -> endsInAny(foundRl, validFileExtensions));
    }

    @Override
    protected @NotNull Map<ResourceLocation, QR> prepare(ResourceManager resourceManager, ProfilerFiller profilerFiller) {
        Map<ResourceLocation, QR> mappedQualifiedResources = new Object2ObjectOpenHashMap<>();

        for (Map.Entry<ResourceLocation, Resource> curResourceEntry : resourceManager.listResources(gameRelPath, fileIdFilter).entrySet()) {
            ResourceLocation curResourceId = curResourceEntry.getKey();
            QR builtResource = qualifiedResourceFactory.apply(curResourceId, curResourceEntry.getValue());
            ResourceOps<T> pureOpsById = resourceOpsFactory.apply(curResourceId);

            if (!Objects.equals(builtResource.ops(), pureOpsById)) throw new IllegalStateException(String.format("qualifiedResourceFactory and resourceOpsFactory in listener for path '%s' produced incompatible ResourceOps for resource: %s (got %s '%s' VS %s '%s', respectively)", gameRelPath, curResourceId, builtResource.ops().getClass().getName(), builtResource.ops(), pureOpsById.getClass().getName(), pureOpsById));

            mappedQualifiedResources.put(curResourceId, builtResource);
        }

        return mappedQualifiedResources;
    }

    @Override
    protected void apply(Map<ResourceLocation, QR> resourcesToPoll, ResourceManager resourceManager, ProfilerFiller profilerFiller) {
        Object2ObjectMap<ResourceLocation, LoadedResource<T>> updatedResources = new Object2ObjectOpenHashMap<>(resourcesToPoll.size());

        for (QR curResource : resourcesToPoll.values()) {
            curResource.tryLoad().ifPresent(loadedResource -> updatedResources.put(loadedResource.id(), loadedResource));
        }

        this.mappedResources = updatedResources;

        if (mappedResourcesView == null) this.mappedResourcesView = Object2ObjectMaps.unmodifiable(mappedResources);
    }

    @NotNull
    public String getGameRelativePath() {
        return gameRelPath;
    }

    @NotNull
    public BiFunction<ResourceLocation, Resource, QR> getResourceFactory() {
        return qualifiedResourceFactory;
    }

    @NotNull
    public Function<ResourceLocation, ResourceOps<T>> getResourceOpsFactory() {
        return resourceOpsFactory;
    }

    @NotNull
    public Predicate<ResourceLocation> getFileIdFilter() {
        return fileIdFilter;
    }

    @Nullable
    public Object2ObjectMap<ResourceLocation, LoadedResource<T>> getMappedResources() {
        return mappedResourcesView;
    }

    @ApiStatus.Internal
    public void applySyncedData(Map<ResourceLocation, LoadedResource<T>> syncedResourceMap) { // Should ONLY be called on the main client thread
        if (ClientUtil.onClient()) { // Lil' check to prevent overrides on the server
            this.mappedResources = new Object2ObjectOpenHashMap<>(syncedResourceMap);

            if (mappedResourcesView == null) this.mappedResourcesView = Object2ObjectMaps.unmodifiable(mappedResources);
        }
    }

    protected static boolean endsInAny(ResourceLocation targetId, String... validExtensions) {
        for (String fileExt : validExtensions) {
            if (targetId.getPath().endsWith(fileExt)) return true;
        }

        return false;
    }
}
