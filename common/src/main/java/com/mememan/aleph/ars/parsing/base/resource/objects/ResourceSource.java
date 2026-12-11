package com.mememan.aleph.ars.parsing.base.resource.objects;

import net.minecraft.resources.ResourceLocation;
import org.jetbrains.annotations.NotNull;

import java.io.IOException;
import java.io.InputStream;
import java.io.UncheckedIOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Optional;

public interface ResourceSource extends ArsResource {

    @NotNull
    InputStream open() throws IOException;

    default byte[] readBytes() throws UncheckedIOException {
        try (InputStream content = open()) {
            return content.readAllBytes();
        } catch (IOException e) {
            throw new UncheckedIOException(String.format("Failed to read resource '%s' as bytes", id()), e);
        }
    }

    default String readString(@NotNull Charset charset) throws UncheckedIOException {
        return new String(readBytes(), charset);
    }

    default String readString() throws UncheckedIOException {
        return readString(StandardCharsets.UTF_8);
    }

    default Optional<ResourceSource> resolve(ResourceLocation relativeRef) {
        return Optional.empty();
    }
}
