package com.infovision.framework.utils;

import com.infovision.framework.config.ConfigManager;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

public final class ScreenshotUtils {
    private static final DateTimeFormatter TIMESTAMP_FORMAT = DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss_SSS");

    private ScreenshotUtils() {
    }

    public static Path captureScreenshot(WebDriver driver, String namePrefix) {
        if (!(driver instanceof TakesScreenshot screenshotDriver)) {
            throw new IllegalStateException("Active WebDriver does not support screenshots.");
        }

        String screenshotDirectory = ConfigManager.getInstance().getScreenshots().getDirectory();
        Path outputDirectory = Path.of(screenshotDirectory);

        try {
            Files.createDirectories(outputDirectory);
            Path source = screenshotDriver.getScreenshotAs(OutputType.FILE).toPath();
            Path destination = outputDirectory.resolve(buildFileName(namePrefix));
            Files.copy(source, destination, StandardCopyOption.REPLACE_EXISTING);
            return destination;
        } catch (IOException exception) {
            throw new IllegalStateException("Unable to capture screenshot for " + namePrefix, exception);
        }
    }

    private static String buildFileName(String namePrefix) {
        String sanitizedPrefix = namePrefix == null || namePrefix.isBlank()
                ? "screenshot"
                : namePrefix.replaceAll("[^a-zA-Z0-9-_]", "_");
        return sanitizedPrefix + "_" + LocalDateTime.now().format(TIMESTAMP_FORMAT) + ".png";
    }
}