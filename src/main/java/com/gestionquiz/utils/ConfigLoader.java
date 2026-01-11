package com.gestionquiz.utils;

import java.io.InputStream;
import java.util.Properties;

public class ConfigLoader {

    public static Properties loadProperties(String fileName) {
        Properties properties = new Properties();

        try (InputStream input =
                     ConfigLoader.class
                             .getClassLoader()
                             .getResourceAsStream(fileName)) {

            if (input == null) {
                throw new RuntimeException("Fichier " + fileName + " introuvable");
            }

            properties.load(input);

        } catch (Exception e) {
            e.printStackTrace();
        }

        return properties;
    }
}
