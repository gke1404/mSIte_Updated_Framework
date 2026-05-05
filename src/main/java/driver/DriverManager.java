package driver;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.remote.SupportsContextSwitching;
import org.openqa.selenium.remote.DesiredCapabilities;
import utils.CredsLoader;

import java.net.URL;
import java.nio.file.Paths;
import java.time.Duration;
import java.util.List;
import java.util.Map;

public class DriverManager {

    private static AppiumDriver driver;

    public static AppiumDriver getDriver() {
        return driver;
    }

    public static AppiumDriver createDriver() {

        try {
            System.out.println(" **** Driver initialization started ***** ");

            String platformName = System.getProperty("platformName", "ANDROID");
            String deviceName = System.getProperty("deviceName", "Android");
            String url = CredsLoader.getInstance().get("prodURL");
            String appiumServerUrl = System.getProperty("appiumServerUrl", "http://localhost:4723");
            String chromeDriverPath = System.getProperty(
                    "chromedriverExecutable",
                    Paths.get("src", "test", "resources", "credentials", "chromedriver-win64", "chromedriver.exe")
                            .toAbsolutePath()
                            .toString()
            );

            DesiredCapabilities capabilities = new DesiredCapabilities();

            capabilities.setCapability("platformName", platformName);
            capabilities.setCapability("browserName", "Chrome");
            capabilities.setCapability("appium:autoGrantPermissions", true);
            capabilities.setCapability("appium:disableWindowAnimation", true);
            capabilities.setCapability("appium:newCommandTimeout", 300);
            capabilities.setCapability("appium:automationName", "UiAutomator2");
            capabilities.setCapability("appium:deviceName", deviceName);
            capabilities.setCapability("appium:chromedriverExecutable", chromeDriverPath);
            capabilities.setCapability("appium:ensureWebviewsHavePages", true);
            capabilities.setCapability("appium:chromeOptions", Map.of(
                    "androidPackage", "com.android.chrome",
                    "args", List.of("--disable-fre", "--no-first-run")
            ));

            driver = new AndroidDriver(new URL(appiumServerUrl), capabilities);

            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

            driver.get(url);
            switchToWebContext(driver);

            System.out.println(" ***** Driver initialization completed ***** ");
            return driver;

        } catch (Exception e) {
            throw new RuntimeException(" ***** Driver initialization failed ***** ", e);
        }
    }

    private static void switchToWebContext(AppiumDriver driver) throws InterruptedException {
        if (!(driver instanceof SupportsContextSwitching contextDriver)) {
            throw new IllegalStateException("Driver does not support Appium context switching.");
        }

        long endTime = System.currentTimeMillis() + Duration.ofSeconds(15).toMillis();

        while (System.currentTimeMillis() < endTime) {
            for (String contextName : contextDriver.getContextHandles()) {
                if (contextName.contains("CHROMIUM") || contextName.contains("WEBVIEW")) {
                    contextDriver.context(contextName);
                    System.out.println("Switched to Appium web context: " + contextName);
                    return;
                }
            }
            Thread.sleep(500);
        }

        throw new IllegalStateException(
                "Unable to switch to msite web context. Current contexts: " + contextDriver.getContextHandles()
        );
    }
}
