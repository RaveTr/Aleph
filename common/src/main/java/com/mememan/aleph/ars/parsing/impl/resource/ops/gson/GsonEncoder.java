package com.mememan.aleph.ars.parsing.impl.resource.ops.gson;

import com.google.gson.JsonElement;
import com.mememan.aleph.ars.parsing.base.resource.ops.ArsEncoder;

import java.nio.charset.StandardCharsets;

public final class GsonEncoder implements ArsEncoder<JsonElement> {
    public static final GsonEncoder INSTANCE = new GsonEncoder();

    private GsonEncoder() {

    }

    @Override
    public byte[] encode(JsonElement info) {
        return info.toString().getBytes(StandardCharsets.UTF_8);
    }
}
