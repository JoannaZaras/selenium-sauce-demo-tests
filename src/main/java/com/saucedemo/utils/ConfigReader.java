package com.saucedemo.utils;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader {
    private static final Logger logger = LoggerFactory.getLogger(ConfigReader.class);
    private static Properties properties;

    static {
        try (FileInputStream input = new FileInputStream("src/test/resources/config.properties")) {
            properties = new Properties();
            properties.load(input);
            logger.info("Konfiguracja załadowana pomyślnie.");
        } catch (IOException e) {
            logger.error("Błąd podczas ładowania pliku config.properties: {}", e.getMessage());
            throw new RuntimeException("Nie udało się załadować konfiguracji testowej", e);
        }
    }

    public static String getProperty(String key) {
        return properties.getProperty(key);
    }
}