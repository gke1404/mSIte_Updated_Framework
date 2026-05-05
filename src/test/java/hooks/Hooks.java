package hooks;

import context.TestContext;
import driver.DriverManager;
import io.appium.java_client.AppiumDriver;
import io.cucumber.java.*;
import io.qameta.allure.Allure;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import utils.*;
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
