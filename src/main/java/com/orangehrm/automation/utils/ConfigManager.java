package com.orangehrm.automation.utils;

import java.io.InputStream;
import java.util.Properties;

/**
 * Singleton configuration manager to load and provide framework properties.
 * Thread-safe lazy initialization.
 */
public final class ConfigManager {

    private static final Properties PROPERTIES = new Properties();
    private static volatile ConfigManager instance;

    private ConfigManager() {
        try (InputStream inputStream = getClass().getClassLoader()
                .getResourceAsStream("config.properties")) {
            if (inputStream == null) {
                throw new IllegalStateException("config.properties not found in classpath");
            }
            PROPERTIES.load(inputStream);
        } catch (Exception e) {
            throw new IllegalStateException("Failed to load configuration file", e);
        }
    }

    public static ConfigManager getInstance() {
        if (instance == null) {
            synchronized (ConfigManager.class) {
                if (instance == null) {
                    instance = new ConfigManager();
                }
            }
        }
        return instance;
    }

    public String getProperty(String key) {
        String value = PROPERTIES.getProperty(key);
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException("Missing or empty configuration key: " + key);
        }
        return value.trim();
    }

    public String getProperty(String key, String defaultValue) {
        return PROPERTIES.getProperty(key, defaultValue);
    }

    public int getIntProperty(String key) {
        return Integer.parseInt(getProperty(key));
    }

}