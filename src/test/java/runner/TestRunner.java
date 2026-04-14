package runner;

import hooks.JvmReport;
import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import io.cucumber.testng.FeatureWrapper;
import io.cucumber.testng.PickleWrapper;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

@CucumberOptions(
        features = "src/test/resources/features",
        glue = {"stepDefinitions", "hooks"},
        plugin = {
                "pretty"
                , "json:target/Reports/cucumber-report.json"
                , "html:target/Reports/cucumber.html"
                , "junit:target/Reports/SS_Apps_Regression_Report.xml"
                , "io.qameta.allure.cucumber7jvm.AllureCucumber7Jvm"
                , "com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:"
        },
        monochrome = true,
        dryRun = false
)
public class TestRunner extends AbstractTestNGCucumberTests {

    private static final int MAX_RETRY_COUNT = 1;

    @Override
    @Test(dataProvider = "scenarios")
    public void runScenario(PickleWrapper pickleWrapper, FeatureWrapper featureWrapper) {
        Throwable lastFailure = null;

        for (int attempt = 0; attempt <= MAX_RETRY_COUNT; attempt++) {
            try {
                if (attempt > 0) {
                    System.out.println(String.format(
                            "RETRYING (%d/%d): %s",
                            attempt,
                            MAX_RETRY_COUNT,
                            scenarioKey(pickleWrapper, featureWrapper)
                    ));
                }
                super.runScenario(pickleWrapper, featureWrapper);
                return;
            } catch (Throwable failure) {
                lastFailure = failure;
            }
        }

        System.out.println(String.format(
                "FINAL FAILURE AFTER RETRIES (%d/%d): %s",
                MAX_RETRY_COUNT,
                MAX_RETRY_COUNT,
                scenarioKey(pickleWrapper, featureWrapper)
        ));
        try {
            throw lastFailure;
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    @DataProvider(parallel = false)
    public Object[][] scenarios() {
        return super.scenarios();
    }

    @AfterSuite
    public void generateReport() {
        JvmReport.report("target/Reports/cucumber-report.json");
    }

    private String scenarioKey(PickleWrapper pickleWrapper, FeatureWrapper featureWrapper) {
        return featureWrapper.toString() + " :: " + pickleWrapper.toString();
    }
}
