package com.infovision.framework.driver;

import com.infovision.framework.config.ConfigManager;
import com.infovision.framework.config.FrameworkConfig;
import io.github.bonigarcia.wdm.WebDriverManager;
import java.time.Duration;
import java.util.Locale;
import java.util.Objects;
import org.openqa.selenium.PageLoadStrategy;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

public final class DriverFactory {
    private DriverFactory() {
    }

    public static WebDriver createDriver() {
        ConfigManager configManager = ConfigManager.getInstance();
        FrameworkConfig config = configManager.getConfig();
        String browser = configManager.getBrowser().toLowerCase(Locale.ROOT);

        WebDriver driver = switch (browser) {
            case "chrome" -> createChromeDriver(config);
            case "firefox" -> createFirefoxDriver(config);
            case "edge" -> createEdgeDriver(config);
            default -> throw new IllegalArgumentException("Unsupported browser configured: " + browser);
        };

        try {
            DriverManager.setDriver(driver);
            applyTimeouts(driver, config.getTimeouts(), config.getBrowserOptions());
            return driver;
        } catch (RuntimeException exception) {
            driver.quit();
            DriverManager.unload();
            throw exception;
        }
    }

    private static WebDriver createChromeDriver(FrameworkConfig config) {
        WebDriverManager.chromedriver().setup();
        ChromeOptions options = new ChromeOptions();
        configureSharedOptions(options, config);
        return new ChromeDriver(options);
    }

    private static WebDriver createFirefoxDriver(FrameworkConfig config) {
        WebDriverManager.firefoxdriver().setup();
        FirefoxOptions options = new FirefoxOptions();
        configureSharedOptions(options, config);
        return new FirefoxDriver(options);
    }

    private static WebDriver createEdgeDriver(FrameworkConfig config) {
        WebDriverManager.edgedriver().setup();
        EdgeOptions options = new EdgeOptions();
        configureSharedOptions(options, config);
        return new EdgeDriver(options);
    }

    private static void configureSharedOptions(ChromeOptions options, FrameworkConfig config) {
        options.setPageLoadStrategy(PageLoadStrategy.NORMAL);
        if (config.getBrowserOptions().isHeadless()) {
            options.addArguments("--headless=new");
        }
        if (config.getBrowserOptions().isStartMaximized()) {
            options.addArguments("--start-maximized");
        }
    }

    private static void configureSharedOptions(FirefoxOptions options, FrameworkConfig config) {
        options.setPageLoadStrategy(PageLoadStrategy.NORMAL);
        if (config.getBrowserOptions().isHeadless()) {
            options.addArguments("-headless");
        }
    }

    private static void configureSharedOptions(EdgeOptions options, FrameworkConfig config) {
        options.setPageLoadStrategy(PageLoadStrategy.NORMAL);
        if (config.getBrowserOptions().isHeadless()) {
            options.addArguments("--headless=new");
        }
        if (config.getBrowserOptions().isStartMaximized()) {
            options.addArguments("--start-maximized");
        }
    }

    private static void applyTimeouts(
            WebDriver driver,
            FrameworkConfig.TimeoutConfig timeouts,
            FrameworkConfig.BrowserOptions browserOptions) {
        Duration implicitWait = Objects.requireNonNull(Duration.ofSeconds(timeouts.getImplicitWaitSeconds()));
        Duration pageLoadTimeout = Objects.requireNonNull(Duration.ofSeconds(timeouts.getPageLoadTimeoutSeconds()));

        driver.manage().timeouts().implicitlyWait(implicitWait);
        driver.manage().timeouts().pageLoadTimeout(pageLoadTimeout);

        if (shouldMaximizeWindow(browserOptions)) {
            driver.manage().window().maximize();
        }
    }

    private static boolean shouldMaximizeWindow(FrameworkConfig.BrowserOptions browserOptions) {
        return browserOptions.isStartMaximized() && !browserOptions.isHeadless();
    }
}
