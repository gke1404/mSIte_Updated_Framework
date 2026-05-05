package utils;

import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.Capabilities;

import java.io.File;
import java.io.FileWriter;
import java.nio.file.Path;
import java.util.Properties;

public class AllureEnvironmentWriter {

    public static void createEnvironment(AppiumDriver driver) {

        if (driver == null) {
            System.out.println("Driver is null. Skipping Allure environment creation.");
            return;
        }

        try {
            Capabilities capabilities = driver.getCapabilities();
            Properties props = new Properties();
            props.setProperty("Environment", System.getProperty("env", "PROD").toUpperCase());
            props.setProperty("Automation", "Shoppers Stop Msite Regression");
            props.setProperty("Channel", "Msite");
            props.setProperty("Browser", valueOrDefault(capabilities.getBrowserName(), "chrome"));
            props.setProperty("Browser Version", valueOrDefault(capabilities.getBrowserVersion(), "unknown"));
            props.setProperty("Platform", valueOrDefault(String.valueOf(capabilities.getPlatformName()), "unknown"));
            props.setProperty("Mobile Device", System.getProperty("mobileDevice", "Pixel 7"));

            String baseUrl = System.getProperty("baseUrl");
            if (baseUrl != null && !baseUrl.isBlank()) {
                props.setProperty("Base URL", baseUrl);
            }

            Path resultsDir = AllurePaths.resultsDir();
            File file = resultsDir.resolve("environment.properties").toFile();
            file.getParentFile().mkdirs();

            FileWriter writer = new FileWriter(file);
            props.store(writer, "Allure Environment Details");
            writer.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static String valueOrDefault(String value, String fallback) {
        return value == null || value.isBlank() || value.equalsIgnoreCase("null") ? fallback : value;
    }
}
