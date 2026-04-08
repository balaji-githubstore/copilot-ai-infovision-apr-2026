package com.infovision.framework.pages;

import com.infovision.framework.locators.HomePageLocators;
import org.openqa.selenium.WebDriver;

public class HomePage extends BasePage {
    public HomePage(WebDriver driver) {
        super(driver);
    }

    public boolean isLoaded() {
        return waitUtils.waitForTitleContains("Example Domain")
                && isDisplayed(HomePageLocators.PAGE_HEADING);
    }

    public String getHeadingText() {
        return getText(HomePageLocators.PAGE_HEADING);
    }

    public boolean isMoreInformationLinkVisible() {
        return isDisplayed(HomePageLocators.MORE_INFORMATION_LINK);
    }
}