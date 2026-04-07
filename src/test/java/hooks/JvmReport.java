
package hooks;

import net.masterthought.cucumber.Configuration;
import net.masterthought.cucumber.ReportBuilder;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

public class JvmReport {

    public static void report(String jsonPath) {

        String platform = System.getProperty("platformName", "Android");
        File reportOutputDirectory = new File("target/jvm-report");

        // Dynamic Project Name
        String projectName = platform.equalsIgnoreCase("iOS")
                ? "Shoppers Stop - iOS Regression"
                : "Shoppers Stop - Android Regression";

        Configuration config = new Configuration(reportOutputDirectory, projectName);

        // ==== PLATFORM SPECIFIC CLASSIFICATIONS ====
        if (platform.equalsIgnoreCase("Android")) {
            config.addClassifications("Platform", "Android");
            config.addClassifications("Device", "Pixel 3");
            config.addClassifications("Version", "13");
            config.addClassifications("Environment", "UAT");
        } else {
            config.addClassifications("Platform", "iOS");
            config.addClassifications("Device", "iPhone 7 Plus");
            config.addClassifications("Version", "15.8.4");
            config.addClassifications("Environment", "UAT");
        }
        config.addClassifications("Tester", "Gopalakrishnan Palanisamy");

        // JSON File
        List<String> jsonFiles = new ArrayList<>();
        jsonFiles.add(jsonPath);

        // Build Report
        ReportBuilder reportBuilder = new ReportBuilder(jsonFiles, config);
        reportBuilder.generateReports();
    }
}
