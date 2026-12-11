package com.mememan.aleph.ars.parsing.base.resource.objects;

import com.mememan.aleph.ars.parsing.base.resource.ops.ArsEncoder;
import com.mememan.aleph.ars.parsing.base.resource.ops.ArsSyncSerDes;
import com.mememan.aleph.ars.parsing.base.resource.ops.ResourceOps;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.resources.ResourceLocation;
import org.jetbrains.annotations.NotNull;

public record LoadedResource<T>(@NotNull ResourceLocation id, @NotNull T info, @NotNull ResourceOps<T> ops) implements EncodableResource<T>, SyncableResource<T> {

    @Override
    public @NotNull ArsEncoder<T> encoder() {
        return ops;
    }

    @Override
    public @NotNull ArsSyncSerDes<T> syncCodec() {
        return ops;
    }

    public void write(FriendlyByteBuf buf) {
        ops.write(buf, info);
    }
}
