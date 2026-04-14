package utils;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Path;

public class AllureCategoryWriter {

    public static void createCategories() {

        String categoriesJson = """
        [
          {
            "name": "Product defects",
            "matchedStatuses": ["failed"],
            "messageRegex": ".*AssertionError.*|.*Expected.*but.*|.*Validation failed.*"
          },
          {
            "name": "Automation issues",
            "matchedStatuses": ["failed"],
            "messageRegex": ".*NoSuchElementException.*|.*TimeoutException.*|.*StaleElementReferenceException.*|.*ElementNotInteractableException.*"
          },
          {
            "name": "Environment issues",
            "matchedStatuses": ["broken"],
            "messageRegex": ".*RuntimeException.*|.*Connection refused.*|.*Could not start a new session.*"
          }
        ]
        """;

        try {
            Path resultsDir = AllurePaths.resultsDir();
            File file = resultsDir.resolve("categories.json").toFile();
            file.getParentFile().mkdirs();

            FileWriter writer = new FileWriter(file);
            writer.write(categoriesJson);
            writer.close();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
