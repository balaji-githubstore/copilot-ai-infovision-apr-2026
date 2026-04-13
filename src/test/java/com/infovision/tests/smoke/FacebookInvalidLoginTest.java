package com.infovision.tests.smoke;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.is;

import com.fasterxml.jackson.core.type.TypeReference;
import com.infovision.framework.pages.FacebookLoginPage;
import com.infovision.framework.utils.JsonTestDataReader;
import com.infovision.tests.base.BaseTest;
import java.util.List;
import java.util.Map;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class FacebookInvalidLoginTest extends BaseTest {
    private static final String TEST_DATA_RESOURCE = "testdata/invalid-login-test-data.json";

    @Test(dataProvider = "invalidLoginData", description = "Verify Facebook login rejects invalid credentials and keeps the login experience available")
    public void shouldKeepUserOnLoginExperienceForInvalidCredentials(
            String testCaseId,
            String username,
            String password) {
        FacebookLoginPage facebookLoginPage = new FacebookLoginPage(getDriver());
        facebookLoginPage.open();

        assertThat("Facebook login page should be loaded before attempting login", facebookLoginPage.isLoaded(), is(true));

        facebookLoginPage.attemptLogin(username, password);

        assertThat("Invalid login case " + testCaseId + " should keep the user on the Facebook login experience",
                facebookLoginPage.isStillOnFacebookLoginExperience(), is(true));
        assertThat("Invalid login case " + testCaseId + " should leave the login form available",
                facebookLoginPage.isLoginFormAvailable(), is(true));
    }

    @DataProvider(name = "invalidLoginData")
    public Object[][] invalidLoginData() {
        Map<String, List<Map<String, String>>> payload = JsonTestDataReader.readValue(
                TEST_DATA_RESOURCE,
                new TypeReference<>() { });

        return payload.getOrDefault("testCases", List.of()).stream()
                .map(this::toDataRow)
                .toArray(Object[][]::new);
    }

    private Object[] toDataRow(Map<String, String> testCase) {
        String username = valueOrEmpty(testCase.get("username"));
        String password = valueOrEmpty(testCase.get("password"));
        return new Object[] {
                testCase.getOrDefault("testCaseId", "UNKNOWN"),
                username,
                password
        };
    }

    private String valueOrEmpty(String value) {
        return value == null ? "" : value;
    }
}