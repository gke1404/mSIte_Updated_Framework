package utils;

import java.io.FileReader;
import java.util.Properties;

public class PropertyUtils {

    public static Properties load(String path) {
        try {
            Properties props = new Properties();
            props.load(new FileReader(path));
            return props;
        } catch (Exception e) {
            throw new RuntimeException("Failed to load properties: " + path, e);
        }
    }
}
