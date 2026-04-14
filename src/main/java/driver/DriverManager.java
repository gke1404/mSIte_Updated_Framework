package driver;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.ios.IOSDriver;
import org.openqa.selenium.remote.DesiredCapabilities;

import java.net.URL;
import java.time.Duration;

public class DriverManager {

    private static AppiumDriver driver;

    private DriverManager() {}

    public static AppiumDriver createDriver() {

        try {
            System.out.println(" ***** Driver initialization started ***** ");

            String platformName = System.getProperty("platformName");
            String deviceName = System.getProperty("deviceName");
            String deviceUDID = System.getProperty("deviceUDID");

            if (platformName == null || platformName.isEmpty()) {
                throw new RuntimeException(" ***** platformName system property is not set ***** ");
            }

            DesiredCapabilities capabilities = new DesiredCapabilities();

            // -------- COMMON --------
            capabilities.setCapability("platformName", platformName);
            capabilities.setCapability("appium:newCommandTimeout", 300);

            // -------- ANDROID --------
            if (platformName.equalsIgnoreCase("Android")) {

                capabilities.setCapability("appium:automationName", "UiAutomator2");
                capabilities.setCapability("appium:deviceName", deviceName);

                capabilities.setCapability("appium:autoGrantPermissions", true);
                capabilities.setCapability("appium:disableWindowAnimation", true);

                capabilities.setCapability("appium:appPackage", "shoppersstop.shoppersstop");
                capabilities.setCapability("appium:appActivity", "shoppersstop.shoppersstop/.MainActivity");

                driver = new AndroidDriver(new URL("http://localhost:4723"), capabilities);
            }

            // -------- IOS --------
            else if (platformName.equalsIgnoreCase("iOS")) {

                capabilities.setCapability("appium:automationName", "XCUITest");
                capabilities.setCapability("appium:deviceName", deviceName);
                capabilities.setCapability("appium:udid", deviceUDID);
                capabilities.setCapability("appium:bundleId", "com.shoppersstop.apps");

                // App behavior
                capabilities.setCapability("appium:noReset", true);
                capabilities.setCapability("appium:fullReset", false);
                capabilities.setCapability("appium:dontStopAppOnReset", true);
                capabilities.setCapability("appium:shouldTerminateApp", false);

                // Performance tuning
                capabilities.setCapability("appium:waitForQuiescence", false);
                capabilities.setCapability("appium:shouldWaitForQuiescence", false);
                capabilities.setCapability("appium:waitForIdleTimeout", 0);
                capabilities.setCapability("appium:simpleIsVisibleCheck", true);

                // WDA optimization
                capabilities.setCapability("appium:useNewWDA", false);
                capabilities.setCapability("appium:usePrebuiltWDA", true);
                capabilities.setCapability("appium:wdaStartupRetries", 1);
                capabilities.setCapability("appium:wdaStartupRetryInterval", 10000);

                // Parallel execution support
                capabilities.setCapability("appium:wdaLocalPort",
                        System.getProperty("wdaLocalPort", "8100"));

                driver = new IOSDriver(new URL("http://localhost:4723"), capabilities);
            }

            else {
                throw new RuntimeException("Unsupported platform: " + platformName);
            }

            // IMPORTANT: Reduce implicit wait
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));

            System.out.println(" ***** Driver initialization completed ***** ");

            return driver;

        } catch (Exception e) {
            throw new RuntimeException(" ***** Driver initialization failed ***** ", e);
        }
    }
}

//package driver;
//
//import io.appium.java_client.AppiumDriver;
//import io.appium.java_client.android.AndroidDriver;
//import io.appium.java_client.ios.IOSDriver;
//import org.openqa.selenium.remote.DesiredCapabilities;
//
//import java.net.URL;
//import java.time.Duration;
//
//public class DriverManager {
//
//    private static AppiumDriver driver;
//
//    private DriverManager() {
//    }
//
//    public static AppiumDriver createDriver() {
//
//        try {
//            System.out.println(" **** Driver initialization started ***** ");
//
//            String platformName = System.getProperty("platformName");
//            String deviceName = System.getProperty("deviceName");
//            String deviceUDID = System.getProperty("deviceUDID");
//            String appPath = System.getProperty("user.dir") + "/src/test/resources/credentials/app-prod-release_8.9.41.apk";
//
//            if (platformName == null || platformName.isEmpty()) {
//                throw new RuntimeException(" ***** platformName system property is not set ***** ");
//            }
//
//            DesiredCapabilities capabilities = new DesiredCapabilities();
//
//            // -------- PLATFORM COMMON --------
//            capabilities.setCapability("platformName", platformName);
//            capabilities.setCapability("appium:autoGrantPermissions", true);
//            capabilities.setCapability("appium:includeFlutterGraph", true);
//            capabilities.setCapability("appium:disableWindowAnimation", true);
//            capabilities.setCapability("appium:newCommandTimeout", 300);
//
//            // -------- ANDROID --------
//            if (platformName.equalsIgnoreCase("Android")) {
//
//                capabilities.setCapability("appium:automationName", "UiAutomator2");
//                capabilities.setCapability("appium:deviceName", System.getProperty("deviceName", deviceName));
////                capabilities.setCapability("appium:app", appPath);
//                capabilities.setCapability("appium:appPackage", "shoppersstop.shoppersstop");
//                capabilities.setCapability("appium:appActivity", "shoppersstop.shoppersstop/.MainActivity");
//
//                driver = new AndroidDriver(new URL("http://localhost:4723"), capabilities);
//
//            }
//
//            // -------- IOS --------
//            else if (platformName.equalsIgnoreCase("iOS")) {
//
//                capabilities.setCapability("appium:automationName", "XCUITest");
//                capabilities.setCapability("appium:deviceName", deviceName);
//                capabilities.setCapability("appium:udid", deviceUDID);
//                capabilities.setCapability("appium:bundleId", "com.shoppersstop.apps");
//
//                // CRITICAL FOR APP NOT CLOSING
//                capabilities.setCapability("appium:noReset", true);
//                capabilities.setCapability("appium:fullReset", false);
//                capabilities.setCapability("appium:dontStopAppOnReset", true);
//                capabilities.setCapability("appium:shouldTerminateApp", false);
//
//                // WDA STABILITY
//                capabilities.setCapability("appium:useNewWDA", false);
//                capabilities.setCapability("appium:usePrebuiltWDA", true);
//                capabilities.setCapability("appium:waitForQuiescence", false);
//                capabilities.setCapability("appium:newCommandTimeout", 500);
//
//                driver = new IOSDriver(new URL("http://localhost:4723"), capabilities);
//
//        } else {
//                throw new RuntimeException("Unsupported platform: " + platformName);
//            }
//            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
//
//            System.out.println(" ***** Driver initialization completed ***** ");
//            return driver;
//
//        } catch (Exception e) {
//            throw new RuntimeException(" ***** Driver initialization failed ***** ", e);
//        }
//    }
//}