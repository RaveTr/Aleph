package com.mememan.aleph.ars.parsing.base.resource.objects;

import com.mememan.aleph.ars.parsing.base.resource.ops.ArsDecoder;
import com.mememan.aleph.ars.parsing.base.resource.ops.ArsSyncSerDes;
import com.mememan.aleph.ars.parsing.base.resource.ops.ResourceOps;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.Optional;

public interface QualifiedResource<T> extends ParseableResource<T>, SyncableResource<T> {

    @NotNull
    ResourceOps<T> ops();

    @Override
    default @NotNull ArsDecoder<T> decoder() {
        return ops();
    }

    @Override
    default @NotNull ArsSyncSerDes<T> syncCodec() {
        return ops();
    }

    default LoadedResource<T> load() {
        return ops().load(this);
    }

    default Optional<LoadedResource<T>> tryLoad(@Nullable String errorMsg) {
        return ops().tryLoad(this, errorMsg);
    }

    default Optional<LoadedResource<T>> tryLoad() {
        return tryLoad(null);
    }
}
