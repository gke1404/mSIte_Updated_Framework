package hooks;

import context.TestContext;
import driver.DriverManager;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.InteractsWithApps;
import io.appium.java_client.ios.IOSDriver;
import io.cucumber.java.*;
import io.qameta.allure.Allure;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import pages.LoginPage;
import utils.*;
import pages.LoginPage.*;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicBoolean;

public class Hooks {

    private final TestContext context;
    private static final AtomicBoolean allureCleaned = new AtomicBoolean(false);
    private static final AtomicBoolean categoriesWritten = new AtomicBoolean(false);

    public Hooks(TestContext context) {
        this.context = context;
    }

    // ---------- CLEAN ALLURE ONCE ----------
    @Before(order = 0)
    public void cleanAllureOnce() {
        if (allureCleaned.compareAndSet(false, true)) {
            AllureCleaner.clean();
        }
    }

    // ---------- DRIVER SETUP ----------
    @Before(order = 1)
    public void setUp(Scenario scenario) {
        context.scenario = scenario;
        context.configLoader = ConfigLoader.getInstance();
        context.credsLoader = CredsLoader.getInstance();

        AppiumDriver driver = DriverManager.createDriver();
        context.driver = driver;
        context.loginPage = new LoginPage(driver);
    }

    // ---------- ALLURE ENV ----------
    @Before(order = 2)
    public void writeAllureEnv() {
        AllureEnvironmentWriter.createEnvironment(context.driver);
    }

    // ---------- ALLURE CATEGORIES ----------
    @Before(order = 3)
    public void writeAllureCategories() {
        if (categoriesWritten.compareAndSet(false, true)) {
            AllureCategoryWriter.createCategories();
        }
    }

    // ---------- iOS APP RESTART + LOGIN CONTROL ----------
    @Before(order = 4)
    public void handleIOSAppState() {

        if (context.driver instanceof IOSDriver) {

            InteractsWithApps appDriver = (InteractsWithApps) context.driver;

            appDriver.terminateApp("com.shoppersstop.apps");
            appDriver.activateApp("com.shoppersstop.apps");

            if (context.loginPage.isLoggedIn()) {
                context.loginPage.logout();
                System.out.println(" ***** Logout executed **** ");
            }
        }
    }

    // ---------- SCREENSHOT ON FAILURE ----------
    @After
    public void tearDown(Scenario scenario) throws IOException {

        if (scenario.isFailed() && context.driver != null) {
            File src = ((TakesScreenshot) context.driver)
                    .getScreenshotAs(OutputType.FILE);

            scenario.attach(
                    FileUtils.readFileToByteArray(src),
                    "image/png",
                    "Failure Screenshot"
            );
        }

        if (context.driver != null) {
            context.driver.quit();
        }
    }

    // ---------- ALLURE STEP SCREENSHOT ----------
    @AfterStep
    public void attachScreenshot(Scenario scenario) {
        try {
            if (scenario.isFailed() && context.driver != null) {
                Allure.addAttachment(
                        "Failure Screenshot",
                        "image/png",
                        new ByteArrayInputStream(
                                ((TakesScreenshot) context.driver)
                                        .getScreenshotAs(OutputType.BYTES)
                        ),
                        ".png"
                );
            }
        } catch (Exception ignored) {}
    }
}