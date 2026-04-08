---
description: "Use when writing or modifying Java test classes, TestNG tests, or assertion logic in this automation framework. Enforce Hamcrest assertions instead of bare TestNG Assert calls."
name: "Hamcrest Assertions"
applyTo: "src/test/java/**/*.java"
---
# Hamcrest Assertions

- Use Hamcrest assertions for test verification in Java test sources.
- Prefer `assertThat(...)` with descriptive matchers from `org.hamcrest.Matchers`.
- Do not introduce new `org.testng.Assert.*` assertions when Hamcrest can express the same check.
- Favor readable matcher-based assertions such as `is`, `equalTo`, `containsString`, `hasSize`, `not`, `nullValue`, and `greaterThan`.
- Include an assertion reason string when it improves failure triage.

Example:

```java
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.is;

assertThat("Home page title should contain the product name", driver.getTitle(), containsString("Example"));
assertThat(responseStatusCode, is(200));
```