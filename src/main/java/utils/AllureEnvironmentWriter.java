package utils;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.ios.IOSDriver;

import java.io.File;
import java.io.FileWriter;
import java.util.Properties;

public class AllureEnvironmentWriter {

    public static void createEnvironment(AppiumDriver driver) {

        if (driver == null) {
            System.out.println("Driver is null. Skipping Allure environment creation.");
            return;
        }

        try {
            Properties props = new Properties();
            props.setProperty("Environment", "UAT");
            props.setProperty("Automation", "SSBeauty Apps Regression");

            if (driver instanceof AndroidDriver) {
                props.setProperty("Platform", "Android");
                props.setProperty("Device Name",
                        driver.getCapabilities().getCapability("deviceName").toString());
                props.setProperty("OS Version",
                        driver.getCapabilities().getCapability("platformVersion").toString());
                props.setProperty("App Package",
                        driver.getCapabilities().getCapability("appPackage").toString());

            } else if (driver instanceof IOSDriver) {
                props.setProperty("Platform", "iOS");
                props.setProperty("Device Name",
                        driver.getCapabilities().getCapability("deviceName").toString());
                props.setProperty("OS Version",
                        driver.getCapabilities().getCapability("platformVersion").toString());
            }

            File file = new File("allure-results/environment.properties");
            file.getParentFile().mkdirs();

            FileWriter writer = new FileWriter(file);
            props.store(writer, "Allure Environment Details");
            writer.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
