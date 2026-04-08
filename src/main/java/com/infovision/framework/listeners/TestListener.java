package com.infovision.framework.listeners;

import com.infovision.framework.config.ConfigManager;
import com.infovision.framework.driver.DriverManager;
import com.infovision.framework.utils.ScreenshotUtils;
import java.nio.file.Path;
import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.Reporter;

public class TestListener implements ITestListener {
    @Override
    public void onTestFailure(ITestResult result) {
        if (!ConfigManager.getInstance().getScreenshots().isEnabled()) {
            return;
        }

        if (!ConfigManager.getInstance().getScreenshots().isCaptureOnFailure()) {
            return;
        }

        if (!DriverManager.hasDriver()) {
            return;
        }

        String testName = result.getMethod().getMethodName();
        Path screenshot = ScreenshotUtils.captureScreenshot(DriverManager.getDriver(), testName);
        Reporter.log("Saved failure screenshot: " + screenshot.toAbsolutePath(), true);
    }
}