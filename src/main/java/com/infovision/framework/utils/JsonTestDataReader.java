package com.infovision.framework.utils;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.IOException;
import java.io.InputStream;

public final class JsonTestDataReader {
    private static final ObjectMapper OBJECT_MAPPER = new ObjectMapper()
            .configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);

    private JsonTestDataReader() {
    }

    public static JsonNode readJson(String resourcePath) {
        try (InputStream inputStream = getResourceAsStream(resourcePath)) {
            return OBJECT_MAPPER.readTree(inputStream);
        } catch (IOException exception) {
            throw new IllegalStateException("Unable to read JSON test data from resource: " + resourcePath, exception);
        }
    }

    public static <T> T readValue(String resourcePath, Class<T> targetType) {
        try (InputStream inputStream = getResourceAsStream(resourcePath)) {
            return OBJECT_MAPPER.readValue(inputStream, targetType);
        } catch (IOException exception) {
            throw new IllegalStateException("Unable to map JSON test data from resource: " + resourcePath, exception);
        }
    }

    public static <T> T readValue(String resourcePath, TypeReference<T> typeReference) {
        try (InputStream inputStream = getResourceAsStream(resourcePath)) {
            return OBJECT_MAPPER.readValue(inputStream, typeReference);
        } catch (IOException exception) {
            throw new IllegalStateException("Unable to map JSON test data from resource: " + resourcePath, exception);
        }
    }

    private static InputStream getResourceAsStream(String resourcePath) {
        String normalizedPath = resourcePath.startsWith("/") ? resourcePath : "/" + resourcePath;
        InputStream inputStream = JsonTestDataReader.class.getResourceAsStream(normalizedPath);
        if (inputStream == null) {
            throw new IllegalStateException("JSON test data resource not found: " + normalizedPath);
        }
        return inputStream;
    }
}