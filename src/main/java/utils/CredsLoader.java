package utils;

import java.util.Properties;

public class CredsLoader {

    private static CredsLoader instance;
    private final Properties properties;

    private CredsLoader() {
        String credsPath = System.getProperty("credsFilePath");

        if (credsPath == null || credsPath.trim().isEmpty()) {
            throw new RuntimeException(
                    "credsFilePath system property not provided.\n" +
                            "Example: -DcredsFilePath=/path/credentials_prod.properties"
            );
        }

        properties = PropertyUtils.load(credsPath);
    }

    // Singleton Access
    public static CredsLoader getInstance() {
        if (instance == null) {
            synchronized (CredsLoader.class) {
                if (instance == null) {
                    instance = new CredsLoader();
                }
            }
        }
        return instance;
    }

    // Getter
    public String get(String key) {
        String value = properties.getProperty(key);
        if (value == null) {
            throw new RuntimeException("Missing credential key: " + key);
        }
        return value.trim();
    }
}