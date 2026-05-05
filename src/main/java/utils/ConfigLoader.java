package utils;

import constants.Environment;
import java.util.Properties;

public class ConfigLoader {

    private static ConfigLoader instance;
    private final Properties properties;

    private ConfigLoader() {
        String env = System.getProperty("env", "PROD").toUpperCase();
        Environment environment;

        try {
            environment = Environment.valueOf(env);
        } catch (IllegalArgumentException e) {
            throw new RuntimeException(
                    "Invalid env value: " + env + " | Allowed: DEV, UAT, STAGING, PROD"
            );
        }

        switch (environment) {
            case DEV:
            case UAT:
            case STAGING:
                properties = PropertyUtils.load(
                        "src/test/resources/config/uatconfig.properties");
                break;

            default:
                properties = PropertyUtils.load(
                        "src/test/resources/config/prodconfig.properties");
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
