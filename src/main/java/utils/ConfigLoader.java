package utils;

import constants.Environment;
import java.util.Properties;

public class ConfigLoader {

    private static ConfigLoader instance;
    private final Properties properties;

    private ConfigLoader() {
        String env = System.getProperty("env", "DEV").toUpperCase();
        Environment environment;

        try {
            environment = Environment.valueOf(env);
        } catch (IllegalArgumentException e) {
            throw new RuntimeException(
                    "Invalid env value: " + env + " | Allowed: DEV, PROD"
            );
        }

        switch (environment) {
            case DEV:
                properties = PropertyUtils.load(
                        "src/test/resources/config/devconfig.properties");
                break;

            case PROD:
                properties = PropertyUtils.load(
                        "src/test/resources/config/prodconfig.properties");
                break;

            default:
                throw new RuntimeException("Unsupported environment: " + env);
        }
    }

    // Singleton
    public static ConfigLoader getInstance() {
        if (instance == null) {
            synchronized (ConfigLoader.class) {
                if (instance == null) {
                    instance = new ConfigLoader();
                }
            }
        }
        return instance;
    }

    // Property Getter
    public String get(String key) {
        String value = properties.getProperty(key);
        if (value == null) {
            throw new RuntimeException("Missing config key: " + key);
        }
        return value.trim();
    }
}