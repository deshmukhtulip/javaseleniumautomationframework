
package com.automation.tests.utils;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import org.apache.logging.log4j.Logger;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

public class ScreenshotUtils {

    private static final Logger logger =
            LoggerUtils.getLogger(ScreenshotUtils.class);

    private static final String SCREENSHOT_DIR =
            "target/screenshots/";

    public static String captureScreenshot(
            WebDriver driver, String scenarioName) {

        if (driver == null) {
            System.out.println(
                "Screenshot not captured: Driver is null"
            );
            return null;
        }

        try {

            Path directory = Paths.get(SCREENSHOT_DIR);

            Files.createDirectories(directory);

            String timestamp = LocalDateTime.now()
                    .format(DateTimeFormatter.ofPattern(
                            "yyyyMMdd_HHmmss"
                    ));

            String fileName = scenarioName
                    .replaceAll("[^a-zA-Z0-9]", "_")
                    + "_" + timestamp + ".png";

            File source = ((TakesScreenshot) driver)
                    .getScreenshotAs(OutputType.FILE);

            Path destination = directory.resolve(fileName);

            Files.copy(
                    source.toPath(),
                    destination,
                    StandardCopyOption.REPLACE_EXISTING
            );

            logger.info("Screenshot saved: {}", destination);

            return destination.toString();

        } catch (IOException e) {

            System.out.println(
                    "Screenshot capture failed: "
                    + e.getMessage()
            );

            return null;
        }
    }
}
