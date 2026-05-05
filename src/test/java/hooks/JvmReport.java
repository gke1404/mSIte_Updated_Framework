
package hooks;

import net.masterthought.cucumber.Configuration;
import net.masterthought.cucumber.ReportBuilder;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

public class JvmReport {

    public static void report(String jsonPath) {

        String browser = System.getProperty("browser", "chrome");
        String mobileDevice = System.getProperty("mobileDevice", "Pixel 7");
        String env = System.getProperty("env", "PROD").toUpperCase();
        File reportOutputDirectory = new File("target/jvm-report");

        String projectName = "Shoppers Stop - Msite Regression";

        Configuration config = new Configuration(reportOutputDirectory, projectName);

        config.addClassifications("Channel", "Msite");
        config.addClassifications("Browser", browser);
        config.addClassifications("Mobile Device", mobileDevice);
        config.addClassifications("Environment", env);
        config.addClassifications("Tester", "Gopalakrishnan Palanisamy");

        List<String> jsonFiles = new ArrayList<>();
        jsonFiles.add(jsonPath);

        ReportBuilder reportBuilder = new ReportBuilder(jsonFiles, config);
        reportBuilder.generateReports();
    }
}
