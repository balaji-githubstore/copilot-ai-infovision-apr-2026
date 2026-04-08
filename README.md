# Automation Framework

Maven-based Selenium automation framework using Java 21, TestNG, WebDriverManager, JSON configuration, and Page Object Model structure.

## Prerequisites

- Java 21
- Maven 3.9+
- Chrome, Firefox, or Edge installed locally

## Project Structure

- `src/main/java/com/infovision/framework` contains reusable framework code.
- `src/test/java/com/infovision/tests` contains executable TestNG tests.
- `src/test/resources/config/config.json` contains environment and browser settings.
- `src/test/resources/testng.xml` defines the suite and listener registration.

## Run Commands

Compile only:

```bash
mvn -q -DskipTests compile
```

Run the suite:

```bash
mvn test
```

Override browser or environment:

```bash
mvn test -Dbrowser=firefox -Denvironment=qa
```

## Failure Screenshots

On test failure, the TestNG listener saves screenshots under `target/screenshots` using a timestamped file name.