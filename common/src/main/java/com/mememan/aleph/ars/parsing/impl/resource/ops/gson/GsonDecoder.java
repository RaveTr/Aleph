package com.mememan.aleph.ars.parsing.impl.resource.ops.gson;

import com.google.gson.JsonElement;
import com.google.gson.JsonParser;
import com.mememan.aleph.ars.parsing.base.resource.objects.ResourceSource;
import com.mememan.aleph.ars.parsing.base.resource.ops.ArsDecoder;
import org.jetbrains.annotations.NotNull;

public final class GsonDecoder implements ArsDecoder<JsonElement> {
    public static final GsonDecoder INSTANCE = new GsonDecoder();

    private GsonDecoder() {

    }

    @Override
    public JsonElement decode(@NotNull ResourceSource source) {
        return JsonParser.parseString(source.readString());
    }
}
