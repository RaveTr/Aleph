package com.mememan.aleph.ars.parsing.base.resource.ops;

import com.mememan.aleph.AlephConstants;
import com.mememan.aleph.ars.parsing.base.resource.objects.LoadedResource;
import com.mememan.aleph.ars.parsing.base.resource.objects.ResourceSource;
import net.minecraft.resources.ResourceLocation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.Optional;

public interface ResourceOps<T> extends ArsDecoder<T>, ArsEncoder<T>, ArsSyncSerDes<T> {

    default @NotNull LoadedResource<T> load(@NotNull ResourceLocation id, @NotNull T info) {
        return new LoadedResource<>(id, info, this);
    }

    default @NotNull LoadedResource<T> load(@NotNull ResourceSource source) {
        return load(source.id(), decode(source));
    }

    default @NotNull Optional<LoadedResource<T>> tryLoad(@NotNull ResourceSource source, @Nullable String errorMsg) {
        try {
            return Optional.of(load(source));
        } catch (RuntimeException e) {
            AlephConstants.LOGGER.error("Failed to load ARS resource '{}' with error: {}", source.id(), errorMsg, e);
            return Optional.empty();
        }
    }

    default @NotNull Optional<LoadedResource<T>> tryLoad(@NotNull ResourceSource source) {
        return tryLoad(source, null);
    }
}
