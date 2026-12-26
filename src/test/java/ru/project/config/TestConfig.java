package ru.project.config;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

/** Loads test settings from config.properties; JVM properties can override them. */
public final class TestConfig {
    private static final Properties SETTINGS = new Properties();

    static {
        try (InputStream input = TestConfig.class.getClassLoader().getResourceAsStream("config.properties")) {
            if (input != null) SETTINGS.load(input);
        } catch (IOException e) {
            throw new ExceptionInInitializerError(e);
        }
    }

    private TestConfig() { }

    public static String get(String key, String defaultValue) {
        String configured = SETTINGS.getProperty(key, defaultValue);
        String override = System.getProperty(key);
        // Maven may pass an empty profile property; treat that as unset so config.properties applies.
        return override == null || override.isBlank() ? configured.trim() : override.trim();
    }
}
