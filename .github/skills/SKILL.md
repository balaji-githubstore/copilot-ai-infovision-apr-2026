---
name: skills
description: 'Use when creating or updating Selenium UI automation in this repository. Prefer creating the automation flow directly in the test class first, validate it, and only then extract a Page Object Model structure when the flow is stable or reused.'
argument-hint: 'Provide the feature, page, user flow, or test scenario to automate.'
user-invocable: true
disable-model-invocation: false
---

# Selenium Automation Workflow

## When to Use

- Use for Selenium WebDriver automation tasks in this repository.
- Use when creating a new UI automation scenario from a manual flow or requirement.
- Use when converting a working direct Selenium test into a maintainable Page Object Model implementation.
- Use when the fastest path is to prove the automation in a test class before introducing abstraction.

## Core Rule

- First create the automation script directly in the test class.
- After the scenario works reliably, move reusable locators and interactions into page objects.
- Do not start with a full framework abstraction when the user only needs a single new automated flow.

## Workflow

1. Create or update the TestNG test class with the Selenium steps directly in the test method or a small private helper inside the same test class.
2. Make the scenario executable and verify the selectors, navigation, and assertions work end to end.
3. Keep assertions in the test class and use Hamcrest assertions for Java test sources.
4. Once the flow is stable, identify reusable locators and page-specific actions.
5. Create or update page object classes only for the parts that are reused or clearly belong to one page.
6. Replace duplicated raw Selenium actions in the test with page object method calls.
7. Keep business validation in the test and keep low-level page interactions in the page object.

## Implementation Rules

- Prefer a working test first over premature abstraction.
- Keep the first version simple and local to the test class.
- Extract a page object only when it improves readability, reuse, or maintenance.
- Do not move assertions into page objects.
- Do not hide end-user behavior behind vague helper names.
- Keep selectors out of the final test class after POM extraction.
- Use Hamcrest `assertThat(...)` assertions in `src/test/java`.

## Preferred Output Pattern

### Phase 1: Direct Test Class
- Add the Selenium flow directly in the test class.
- Include navigation, element interaction, and Hamcrest assertions.

### Phase 2: POM Extraction
- Add locator constants or page-specific locators.
- Add page methods for reusable UI interactions.
- Update the test to call the page object while preserving the same assertions.

## Example Approach

1. Add a smoke test that performs login directly in the test class.
2. Verify the login flow passes with clear assertions.
3. Extract `LoginPage` with username entry, password entry, and submit actions.
4. Keep success or error-message assertions in the test class.

## Expected Agent Behavior

- If the user asks for a single automation scenario, start in the test class.
- If the user asks for maintainability or reuse, follow with page object extraction.
- If a page object already exists, extend it instead of duplicating page logic in tests.
- If a page object does not exist yet, do not create one until the direct test flow is proven.