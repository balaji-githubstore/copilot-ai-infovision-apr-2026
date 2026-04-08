package com.infovision.framework.config;

import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.IOException;
import java.io.InputStream;
import java.util.Locale;

public final class ConfigManager {
    private static final String CONFIG_RESOURCE = "/config/config.json";
    private static final ConfigManager INSTANCE = new ConfigManager();

    private final FrameworkConfig frameworkConfig;

    private ConfigManager() {
        this.frameworkConfig = loadConfig();
    }

    public static ConfigManager getInstance() {
        return INSTANCE;
    }

    public FrameworkConfig getConfig() {
        return frameworkConfig;
    }

    public String getEnvironment() {
        return frameworkConfig.getEnvironment();
    }

    public String getBaseUrl() {
        return frameworkConfig.getBaseUrl();
    }

    public String getBrowser() {
        return frameworkConfig.getBrowser();
    }

    public FrameworkConfig.BrowserOptions getBrowserOptions() {
        return frameworkConfig.getBrowserOptions();
    }

    public FrameworkConfig.TimeoutConfig getTimeouts() {
        return frameworkConfig.getTimeouts();
    }

    public FrameworkConfig.ScreenshotConfig getScreenshots() {
        return frameworkConfig.getScreenshots();
    }

    private FrameworkConfig loadConfig() {
        ObjectMapper objectMapper = new ObjectMapper()
                .configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);

        try (InputStream inputStream = ConfigManager.class.getResourceAsStream(CONFIG_RESOURCE)) {
            if (inputStream == null) {
                throw new IllegalStateException("Configuration file not found: " + CONFIG_RESOURCE);
            }

            FrameworkConfig config = objectMapper.readValue(inputStream, FrameworkConfig.class);
            applySystemOverrides(config);
            validate(config);
            return config;
        } catch (IOException exception) {
            throw new IllegalStateException("Unable to load framework configuration from " + CONFIG_RESOURCE, exception);
        }
    }

    private void applySystemOverrides(FrameworkConfig config) {
        String browserOverride = System.getProperty("browser");
        if (isNotBlank(browserOverride)) {
            config.setBrowser(browserOverride.trim().toLowerCase(Locale.ROOT));
        } else if (config.getBrowser() != null) {
            config.setBrowser(config.getBrowser().trim().toLowerCase(Locale.ROOT));
        }

        String environmentOverride = System.getProperty("environment");
        if (isNotBlank(environmentOverride)) {
            config.setEnvironment(environmentOverride.trim());
        }
    }

    private void validate(FrameworkConfig config) {
        requireNotBlank(config.getBaseUrl(), "baseUrl");
        requireNotBlank(config.getBrowser(), "browser");
        requireNotBlank(config.getEnvironment(), "environment");

        if (config.getTimeouts() == null) {
            throw new IllegalStateException("Missing required configuration section: timeouts");
        }

        if (config.getTimeouts().getImplicitWaitSeconds() < 0) {
            throw new IllegalStateException("timeouts.implicitWaitSeconds must be zero or greater");
        }

        if (config.getTimeouts().getExplicitWaitSeconds() <= 0) {
            throw new IllegalStateException("timeouts.explicitWaitSeconds must be greater than zero");
        }

        if (config.getTimeouts().getPageLoadTimeoutSeconds() <= 0) {
            throw new IllegalStateException("timeouts.pageLoadTimeoutSeconds must be greater than zero");
        }

        if (config.getScreenshots() == null) {
            throw new IllegalStateException("Missing required configuration section: screenshots");
        }

        requireNotBlank(config.getScreenshots().getDirectory(), "screenshots.directory");

        if (config.getBrowserOptions() == null) {
            config.setBrowserOptions(new FrameworkConfig.BrowserOptions());
        }
    }

    private void requireNotBlank(String value, String fieldName) {
        if (!isNotBlank(value)) {
            throw new IllegalStateException("Missing required configuration value: " + fieldName);
        }
    }

    private boolean isNotBlank(String value) {
        return value != null && !value.trim().isEmpty();
    }
}
