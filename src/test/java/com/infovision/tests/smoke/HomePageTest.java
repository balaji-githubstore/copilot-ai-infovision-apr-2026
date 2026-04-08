package com.infovision.tests.smoke;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.is;

import com.infovision.framework.pages.HomePage;
import com.infovision.tests.base.BaseTest;
import org.testng.annotations.Test;

public class HomePageTest extends BaseTest {
    @Test(description = "Verify the home page loads through the sample page object")
    public void shouldDisplayContentForConfiguredBaseUrl() {
        HomePage homePage = new HomePage(getDriver());

        assertThat("Home page should be loaded", homePage.isLoaded(), is(true));
        assertThat("Page title should contain the example domain text", homePage.getPageTitle(), containsString("Example Domain"));
        assertThat("Heading should match the sample page", homePage.getHeadingText(), is("Example Domain"));
        assertThat("More information link should be visible", homePage.isMoreInformationLinkVisible(), is(true));
    }
}