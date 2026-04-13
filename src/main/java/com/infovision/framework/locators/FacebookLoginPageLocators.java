package com.infovision.framework.locators;

import org.openqa.selenium.By;

public final class FacebookLoginPageLocators {
    public static final By EMAIL_INPUT = By.name("email");
    public static final By PASSWORD_INPUT = By.name("pass");
    public static final By LOGIN_FORM = By.cssSelector("form");
    public static final By LOGIN_BUTTON = By.xpath(
            "//form[.//input[@name='email'] and .//input[@name='pass']]"
                    + "//div[@role='button' and @aria-label='Log in']");

    private FacebookLoginPageLocators() {
    }
}