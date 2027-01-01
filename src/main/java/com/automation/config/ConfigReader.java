
package com.automation.config;

import java.io.IOException;
import java.io.InputStream;
import java.util.Locale;
import java.util.Properties;

public final class ConfigReader {

    private static final Properties properties =
            new Properties();

    static {

        try (InputStream input =
                     ConfigReader.class
                     .getClassLoader()
                     .getResourceAsStream(
                             Constants.CONFIG_FILE)) {

            if (input == null) {
                throw new IllegalStateException(
                        "Configuration file not found: "
                        + Constants.CONFIG_FILE);
            }

            properties.load(input);

            String environment = System.getProperty(
                    "environment",
                    properties.getProperty("environment")
            );
            if (environment == null || environment.trim().isEmpty()) {
                throw new IllegalStateException(
                        "Environment is not configured in "
                        + Constants.CONFIG_FILE);
            }

            String environmentFile =
                    "config/"
                    + environment.trim().toLowerCase(Locale.ROOT)
                    + ".properties";

            try (InputStream environmentInput =
                         ConfigReader.class
                                 .getClassLoader()
                                 .getResourceAsStream(environmentFile)) {
                if (environmentInput == null) {
                    throw new IllegalStateException(
                            "Environment configuration file not found: "
                            + environmentFile);
                }

                properties.load(environmentInput);
            }

        } catch (IOException e) {

            throw new ExceptionInInitializerError(e);
        }
    }

    private ConfigReader() {
        // Prevent object creation
    }

    public static String getProperty(String key) {

        String value = properties.getProperty(key);

        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Missing configuration property: " + key);
        }

        return value.trim();
    }

    public static int getIntProperty(String key) {

        return Integer.parseInt(getProperty(key));
    }

    public static boolean getBooleanProperty(String key) {

        return Boolean.parseBoolean(getProperty(key));
    }
}
