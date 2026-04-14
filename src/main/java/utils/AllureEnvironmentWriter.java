package utils;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.ios.IOSDriver;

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
            Properties props = new Properties();
            props.setProperty("Environment", "Pre-Production");
            props.setProperty("Automation", "Shoppers Stop Apps Regression");

            if (driver instanceof AndroidDriver) {
                props.setProperty("Platform", "Android");
                props.setProperty("Device Name",
                        driver.getCapabilities().getCapability("deviceName").toString());
                props.setProperty("OS Version",
                        driver.getCapabilities().getCapability("platformVersion").toString());
                props.setProperty("App Package",
                        driver.getCapabilities().getCapability("appPackage").toString());
                props.setProperty("App Version", "8.9.41(7)"
                );

            } else if (driver instanceof IOSDriver) {
                props.setProperty("Platform", "iOS");
                props.setProperty("Device Name",
                        driver.getCapabilities().getCapability("deviceName").toString());
                props.setProperty("OS Version",
                        driver.getCapabilities().getCapability("platformVersion").toString());
                props.setProperty("App Version", "1.5.0(60)"
                        );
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
}
