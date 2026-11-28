package com.apiframework.utils;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;

public final class TemplateLoader {

    private TemplateLoader() { }   // utility class → nobody creates objects of it

    public static String load(String path) {
        // ① find the file inside src/test/resources (the "classpath")
        try (InputStream in = TemplateLoader.class.getClassLoader().getResourceAsStream(path)) {

            // ② file not found → clear error instead of a confusing crash later
            if (in == null) {
                throw new IllegalArgumentException("Template not found: " + path);
            }

            // ③ read all bytes → turn them into text
            return new String(in.readAllBytes(), StandardCharsets.UTF_8);

        } catch (IOException e) {
            throw new RuntimeException("Could not read template: " + path, e);
        }
    }
}