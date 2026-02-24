package com.smriti.automation.ui.locators;

import org.openqa.selenium.By;

public class LoginLocators {

    public static final By USERNAME = By.name("username");
    public static final By PASSWORD = By.name("password");
    public static final By LOGIN_BUTTON = By.xpath("//input[@value='Log In']");
    public static final By LOGOUT_LINK = By.linkText("Log Out");
    public static final By ERROR_MESSAGE = By.cssSelector(".error");
}