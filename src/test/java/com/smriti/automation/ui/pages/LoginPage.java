package com.smriti.automation.ui.pages;

import com.smriti.automation.core.driver.DriverFactory;
import com.smriti.automation.ui.locators.LoginLocators;
import org.openqa.selenium.WebDriver;

public class LoginPage {

    private WebDriver driver;

    public LoginPage() {
        this.driver = DriverFactory.getDriver();
    }

    public void enterUsername(String username) {
        driver.findElement(LoginLocators.USERNAME).sendKeys(username);
    }

    public void enterPassword(String password) {
        driver.findElement(LoginLocators.PASSWORD).sendKeys(password);
    }

    public void clickLogin() {
        driver.findElement(LoginLocators.LOGIN_BUTTON).click();
    }

    public void login(String username, String password) {
        enterUsername(username);
        enterPassword(password);
        clickLogin();
    }

    public boolean isLoginSuccessful() {
        return driver.findElement(LoginLocators.LOGOUT_LINK).isDisplayed();
    }

    public boolean isErrorDisplayed() {
        return driver.findElement(LoginLocators.ERROR_MESSAGE).isDisplayed();
    }
}