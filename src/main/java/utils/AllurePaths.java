package utils;

import java.nio.file.Path;
import java.nio.file.Paths;

public final class AllurePaths {

    private static final String DEFAULT_RESULTS_DIR = "target/allure-results";

    private AllurePaths() {
    }

    public static Path resultsDir() {
        return Paths.get(System.getProperty("allure.results.directory", DEFAULT_RESULTS_DIR));
    }
}
