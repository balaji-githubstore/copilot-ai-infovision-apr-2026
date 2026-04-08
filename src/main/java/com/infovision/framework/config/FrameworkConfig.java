package com.infovision.framework.config;

public class FrameworkConfig {
    private String environment;
    private String baseUrl;
    private String browser;
    private BrowserOptions browserOptions;
    private TimeoutConfig timeouts;
    private ScreenshotConfig screenshots;

    public String getEnvironment() {
        return environment;
    }

    public void setEnvironment(String environment) {
        this.environment = environment;
    }

    public String getBaseUrl() {
        return baseUrl;
    }

    public void setBaseUrl(String baseUrl) {
        this.baseUrl = baseUrl;
    }

    public String getBrowser() {
        return browser;
    }

    public void setBrowser(String browser) {
        this.browser = browser;
    }

    public BrowserOptions getBrowserOptions() {
        return browserOptions;
    }

    public void setBrowserOptions(BrowserOptions browserOptions) {
        this.browserOptions = browserOptions;
    }

    public TimeoutConfig getTimeouts() {
        return timeouts;
    }

    public void setTimeouts(TimeoutConfig timeouts) {
        this.timeouts = timeouts;
    }

    public ScreenshotConfig getScreenshots() {
        return screenshots;
    }

    public void setScreenshots(ScreenshotConfig screenshots) {
        this.screenshots = screenshots;
    }

    public static class BrowserOptions {
        private boolean headless;
        private boolean startMaximized;

        public boolean isHeadless() {
            return headless;
        }

        public void setHeadless(boolean headless) {
            this.headless = headless;
        }

        public boolean isStartMaximized() {
            return startMaximized;
        }

        public void setStartMaximized(boolean startMaximized) {
            this.startMaximized = startMaximized;
        }
    }

    public static class TimeoutConfig {
        private long implicitWaitSeconds;
        private long explicitWaitSeconds;
        private long pageLoadTimeoutSeconds;

        public long getImplicitWaitSeconds() {
            return implicitWaitSeconds;
        }

        public void setImplicitWaitSeconds(long implicitWaitSeconds) {
            this.implicitWaitSeconds = implicitWaitSeconds;
        }

        public long getExplicitWaitSeconds() {
            return explicitWaitSeconds;
        }

        public void setExplicitWaitSeconds(long explicitWaitSeconds) {
            this.explicitWaitSeconds = explicitWaitSeconds;
        }

        public long getPageLoadTimeoutSeconds() {
            return pageLoadTimeoutSeconds;
        }

        public void setPageLoadTimeoutSeconds(long pageLoadTimeoutSeconds) {
            this.pageLoadTimeoutSeconds = pageLoadTimeoutSeconds;
        }
    }

    public static class ScreenshotConfig {
        private boolean enabled;
        private String directory;
        private boolean captureOnFailure;

        public boolean isEnabled() {
            return enabled;
        }

        public void setEnabled(boolean enabled) {
            this.enabled = enabled;
        }

        public String getDirectory() {
            return directory;
        }

        public void setDirectory(String directory) {
            this.directory = directory;
        }

        public boolean isCaptureOnFailure() {
            return captureOnFailure;
        }

        public void setCaptureOnFailure(boolean captureOnFailure) {
            this.captureOnFailure = captureOnFailure;
        }
    }
}
