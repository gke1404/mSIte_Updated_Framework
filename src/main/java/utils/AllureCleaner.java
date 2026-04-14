package utils;

import java.io.File;
import java.nio.file.*;
import java.util.Comparator;

public class AllureCleaner {

    public static void clean() {
        try {
            Path path = AllurePaths.resultsDir();

            if (Files.exists(path)) {
                Files.walk(path)
                        .sorted(Comparator.reverseOrder())
                        .map(Path::toFile)
                        .forEach(File::delete);
            }

            Files.createDirectories(path);
            System.out.println("Allure results cleaned successfully: " + path.toAbsolutePath());

        } catch (Exception e) {
            System.out.println("Failed to clean Allure results: " + e.getMessage());
        }
    }
}
