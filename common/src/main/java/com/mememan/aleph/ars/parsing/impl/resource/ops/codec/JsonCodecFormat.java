package com.mememan.aleph.ars.parsing.impl.resource.ops.codec;

import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonParser;
import com.google.gson.JsonSyntaxException;
import com.mememan.aleph.AlephConstants;
import com.mojang.serialization.DynamicOps;
import com.mojang.serialization.JsonOps;
import io.netty.handler.codec.EncoderException;
import net.minecraft.network.FriendlyByteBuf;
import org.jetbrains.annotations.NotNull;

import java.nio.charset.StandardCharsets;

public class JsonCodecFormat implements CodecFormat<JsonElement> {
    public static final JsonCodecFormat INSTANCE = new JsonCodecFormat(false);
    public static final JsonCodecFormat COMPRESSED = new JsonCodecFormat(true);
    private static final Gson GSON = new Gson();
    private final boolean compressed;

    private JsonCodecFormat(final boolean compressed) {
        this.compressed = compressed;
    }

    @Override
    public @NotNull DynamicOps<JsonElement> codecOps() {
        return compressed ? JsonOps.COMPRESSED : JsonOps.INSTANCE;
    }

    @Override
    public void write(FriendlyByteBuf buf, JsonElement value) {
        if (value == null) {
            AlephConstants.LOGGER.warn("Attempted to write a null JsonElement to FriendlyByteBuf. Skipping...");
            return;
        }

        buf.writeByteArray(GSON.toJson(value).getBytes(StandardCharsets.UTF_8));
    }

    @Override
    public JsonElement read(FriendlyByteBuf buf) {
        try {
            return JsonParser.parseString(new String(buf.readByteArray(), StandardCharsets.UTF_8));
        } catch (JsonSyntaxException e) {
            throw new EncoderException("Failed to read inbound Codec JsonElement with the following exception:", e);
        }
    }
}
