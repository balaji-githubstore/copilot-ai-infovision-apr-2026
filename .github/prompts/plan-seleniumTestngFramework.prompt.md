## Plan: Selenium TestNG Framework Setup

Create a new Maven-based Java 21 Selenium automation framework from scratch with a scalable Page Object Model structure, JSON-based configuration, WebDriverManager-based browser setup, and automatic screenshot capture on test failure. The recommended approach is to separate reusable framework code under main sources, keep executable tests under test sources, and wire lifecycle behavior through a base test plus TestNG listeners so future suites can scale without changing every test class.

**Steps**
1. Bootstrap the Maven project structure and build definition. Create the standard Maven folders under the workspace, add a pom.xml with Java 21 compiler settings, and include Selenium Java, TestNG, WebDriverManager, and a JSON parsing library such as Jackson or Gson. This step also includes configuring Maven Surefire to execute TestNG suites and pass optional system properties like browser or environment overrides.
2. Create the framework package structure under src/main/java. Add packages for config, pages, locators, utils, listeners, and optionally a driver package for driver lifecycle management. This separation is foundational and blocks the implementation steps that depend on shared framework classes.
3. Implement configuration management using JSON. Create a config model plus a ConfigManager that loads src/test/resources/config/config.json once, validates required keys such as baseUrl, browser, timeouts, and screenshot settings, and exposes strongly typed getters to the rest of the framework. This should support future environment-specific expansion without changing test code. Depends on step 1.
4. Implement driver setup with WebDriverManager. Create a DriverFactory or DriverManager class that reads browser settings from ConfigManager, provisions the correct local driver binary via WebDriverManager, applies browser options like headless mode or window state, and stores the WebDriver in ThreadLocal for safe parallel execution. Depends on steps 2 and 3.
5. Implement the base framework classes. Create BasePage with common wrapped actions and waits, and create BaseTest that initializes and tears down the driver in TestNG lifecycle hooks, opens the configured base URL, and exposes the current driver to page objects and listeners. Depends on steps 3 and 4.
6. Add utility support classes in parallel where possible. Create reusable helpers for waits, screenshot handling, date-timestamp naming, and common browser actions. ScreenshotUtil must create the target output directory when missing and return the saved file path so listeners and reports can attach it. This can run in parallel with step 5 once driver/config contracts are defined.
7. Implement failure handling through TestNG listeners. Create a TestListener implementing ITestListener that captures a screenshot in onTestFailure using the active driver from BaseTest or DriverManager, writes files into a configured screenshots folder, and logs the saved path for triage. Register the listener in testng.xml or via annotations. Depends on steps 4 through 6.
8. Create locator and page object examples. Add a locators package with dedicated locator holder classes per page and create corresponding page classes under pages that encapsulate business actions rather than raw Selenium steps. This demonstrates the intended POM usage and prevents selectors from leaking into tests. Depends on step 5.
9. Create the test layer and suite configuration. Add sample TestNG test classes under src/test/java/tests using the page objects, and create src/test/resources/testng.xml with suite settings, listener registration, optional groups, and conservative parallel settings. Depends on steps 5, 7, and 8.
10. Add baseline repository files. Create .gitignore for target, logs, and screenshots; add a README with prerequisites and run commands; and ensure resource folders for config and screenshots are represented consistently. This can run in parallel with steps 8 and 9 after the project layout is fixed.
11. Verify the framework end to end. Run mvn test against the sample suite, confirm WebDriverManager downloads the browser driver, confirm config values are loaded from JSON, and deliberately force a test failure to verify screenshot creation and listener behavior. Depends on steps 1 through 10.

**Relevant files**
- d:\Mine\Company\InfoVision Apr 2026\AutomationFramework\pom.xml — define Java 21 build settings, dependencies, and TestNG/Surefire execution.
- d:\Mine\Company\InfoVision Apr 2026\AutomationFramework\src\main\java\com\infovision\framework\config\ConfigManager.java — central JSON loader and validator for framework settings.
- d:\Mine\Company\InfoVision Apr 2026\AutomationFramework\src\main\java\com\infovision\framework\config\FrameworkConfig.java — typed config model mapping browser, environment, timeout, and screenshot sections.
- d:\Mine\Company\InfoVision Apr 2026\AutomationFramework\src\main\java\com\infovision\framework\driver\DriverFactory.java — create browser-specific WebDriver instances using WebDriverManager.
- d:\Mine\Company\InfoVision Apr 2026\AutomationFramework\src\main\java\com\infovision\framework\driver\DriverManager.java — ThreadLocal storage and retrieval for the active driver.
- d:\Mine\Company\InfoVision Apr 2026\AutomationFramework\src\main\java\com\infovision\framework\pages\BasePage.java — reusable element actions and wait-backed helpers for all page objects.
- d:\Mine\Company\InfoVision Apr 2026\AutomationFramework\src\main\java\com\infovision\framework\locators\HomePageLocators.java — example dedicated locator class showing how selectors stay out of tests.
- d:\Mine\Company\InfoVision Apr 2026\AutomationFramework\src\main\java\com\infovision\framework\pages\HomePage.java — example page object wrapping page-specific flows.
- d:\Mine\Company\InfoVision Apr 2026\AutomationFramework\src\main\java\com\infovision\framework\utils\WaitUtils.java — explicit wait helpers reused by BasePage and tests.
- d:\Mine\Company\InfoVision Apr 2026\AutomationFramework\src\main\java\com\infovision\framework\utils\ScreenshotUtils.java — screenshot file creation with timestamped naming.
- d:\Mine\Company\InfoVision Apr 2026\AutomationFramework\src\main\java\com\infovision\framework\listeners\TestListener.java — TestNG listener for failure hooks and screenshot capture.
- d:\Mine\Company\InfoVision Apr 2026\AutomationFramework\src\test\java\com\infovision\tests\base\BaseTest.java — test lifecycle orchestration, driver init, and teardown.
- d:\Mine\Company\InfoVision Apr 2026\AutomationFramework\src\test\java\com\infovision\tests\smoke\HomePageTest.java — sample executable test proving the POM flow.
- d:\Mine\Company\InfoVision Apr 2026\AutomationFramework\src\test\resources\config\config.json — JSON configuration source for browser, baseUrl, waits, and screenshot directory.
- d:\Mine\Company\InfoVision Apr 2026\AutomationFramework\src\test\resources\testng.xml — suite definition, listener registration, and grouping/parallel settings.
- d:\Mine\Company\InfoVision Apr 2026\AutomationFramework\.gitignore — ignore build outputs and runtime artifacts such as screenshots.
- d:\Mine\Company\InfoVision Apr 2026\AutomationFramework\README.md — setup, prerequisites, and execution instructions.

**Verification**
1. Run mvn -q -DskipTests compile to confirm the Maven structure, dependency graph, and Java 21 configuration are valid.
2. Run mvn test with the TestNG suite to confirm test discovery, listener registration, and base lifecycle wiring.
3. Force a controlled assertion failure in the sample test and verify a PNG file is written under the configured screenshots directory.
4. Switch browser settings in config.json, rerun the suite, and confirm DriverFactory respects the JSON values without code changes.
5. Enable TestNG parallel execution with at least two methods or classes and confirm separate browser sessions are created without driver leakage.

**Decisions**
- Included scope: local Selenium UI automation framework only, using Maven, Java 21, TestNG, WebDriverManager, JSON config, POM structure, and failure screenshots.
- Excluded scope: reporting tools such as Allure or Extent, CI pipeline files, API automation, database helpers, cloud grid integration, and secret-management infrastructure.
- Recommended package naming uses com.infovision to match the workspace context; this can be changed early if your organization has a different base package convention.
- Recommended folder naming uses locators rather than locator for Java package consistency, even though the requirement says locator; if strict singular naming is mandatory, that can be swapped with no architecture impact.

**Further Considerations**
1. Locator package naming: prefer locators for conventional Java package readability; use locator only if you need to mirror an existing internal standard exactly.
2. Config placement: store config.json under test resources so test environments are easy to swap without mixing runtime test data into production-style main resources.
3. Browser support: start with Chrome in the sample path, but structure DriverFactory so Firefox and Edge can be added behind the same config-driven contract.