package com.infovision.framework.pages;

import com.infovision.framework.locators.FacebookLoginPageLocators;
import org.openqa.selenium.Keys;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class FacebookLoginPage extends BasePage {
    private static final String FACEBOOK_LOGIN_URL = "https://www.facebook.com/";

    public FacebookLoginPage(WebDriver driver) {
        super(driver);
    }

    public void open() {
        driver.navigate().to(FACEBOOK_LOGIN_URL);
    }

    public boolean isLoaded() {
        return waitUtils.waitForTitleContains("Facebook")
                && isDisplayed(FacebookLoginPageLocators.EMAIL_INPUT)
                && isDisplayed(FacebookLoginPageLocators.PASSWORD_INPUT);
    }

    public void attemptLogin(String username, String password) {
        type(FacebookLoginPageLocators.EMAIL_INPUT, username);
        type(FacebookLoginPageLocators.PASSWORD_INPUT, password);
        submitLoginForm();
    }

    public boolean isLoginFormAvailable() {
        return isDisplayed(FacebookLoginPageLocators.LOGIN_FORM)
                && isDisplayed(FacebookLoginPageLocators.EMAIL_INPUT)
                && isDisplayed(FacebookLoginPageLocators.PASSWORD_INPUT);
    }

    public boolean isStillOnFacebookLoginExperience() {
        return driver.getCurrentUrl().contains("facebook.com")
                && driver.getTitle().contains("Facebook");
    }

    private void submitLoginForm() {
        try {
            click(FacebookLoginPageLocators.LOGIN_BUTTON);
        } catch (TimeoutException exception) {
            WebElement passwordField = waitUtils.waitForVisible(FacebookLoginPageLocators.PASSWORD_INPUT);
            passwordField.sendKeys(Keys.ENTER);
        }
    }
}