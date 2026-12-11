package com.mememan.aleph.ars.parsing.base.resource.objects;

import com.mememan.aleph.ars.parsing.base.resource.ops.ArsSyncSerDes;
import org.jetbrains.annotations.NotNull;

public interface SyncableResource<T> extends ArsResource {

    @NotNull
    ArsSyncSerDes<T> syncCodec();
}
