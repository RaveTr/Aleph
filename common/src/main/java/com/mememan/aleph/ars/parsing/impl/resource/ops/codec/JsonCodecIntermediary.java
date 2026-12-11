package com.mememan.aleph.ars.parsing.impl.resource.ops.codec;

import com.google.gson.JsonElement;
import com.google.gson.JsonParser;
import com.mememan.aleph.ars.parsing.base.resource.objects.ResourceSource;
import com.mojang.serialization.DynamicOps;
import com.mojang.serialization.JsonOps;
import org.jetbrains.annotations.NotNull;

import java.nio.charset.StandardCharsets;

public final class JsonCodecIntermediary implements CodecIntermediary<JsonElement> {
    public static final JsonCodecIntermediary INSTANCE = new JsonCodecIntermediary(false);
    public static final JsonCodecIntermediary COMPRESSED = new JsonCodecIntermediary(true);
    private final boolean compressed;

    public JsonCodecIntermediary(final boolean compressed) {
        this.compressed = compressed;
    }

    @Override
    public @NotNull DynamicOps<JsonElement> codecOps() {
        return compressed ? JsonOps.COMPRESSED : JsonOps.INSTANCE;
    }

    @Override
    public JsonElement intermediaryFromResource(@NotNull ResourceSource source) {
        return JsonParser.parseString(source.readString());
    }

    @Override
    public byte[] encode(JsonElement intermediaryInfo) {
        return intermediaryInfo.toString().getBytes(StandardCharsets.UTF_8);
    }
}
