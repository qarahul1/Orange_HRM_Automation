package com.orangehrm.automation.pages;

import com.orangehrm.automation.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class LoginPage extends BasePage {

    private static final By USERNAME_INPUT = By.name("username");
    private static final By PASSWORD_INPUT = By.name("password");
    private static final By LOGIN_BUTTON   = By.xpath("//button[@type='submit']");
    private static final By ERROR_MESSAGE  = By.xpath("//p[contains(@class,'oxd-alert-content-text')]");
    private static final By USERNAME_REQUIRED_MSG = By.xpath("//input[@name='username']/ancestor::div[contains(@class,'oxd-input-group')]//span[text()='Required']");
    private static final By PASSWORD_REQUIRED_MSG = By.xpath("//input[@name='password']/ancestor::div[contains(@class,'oxd-input-group')]//span[text()='Required']");

    // UI Locators
    private static final By LOGO = By.xpath("//div[@class='orangehrm-login-logo']/img");
    private static final By FORGOT_PASSWORD_LINK = By.xpath("//p[contains(@class,'orangehrm-login-forgot-header')]");
    private static final By LOGIN_TITLE = By.xpath("//h5[text()='Login']");

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    public LoginPage enterUsername(String username) {
        type(USERNAME_INPUT, username, "Enter username in 'Username' field");
        return this;
    }

    public LoginPage enterPassword(String password) {
        type(PASSWORD_INPUT, password, "Enter password in 'Password' field");
        return this;
    }

    // ✅ Returns DashboardPage (for valid login)
    public DashboardPage clickLoginButton() {
        click(LOGIN_BUTTON, "Click 'Login' button");
        return new DashboardPage(driver);
    }

    // ✅ Returns LoginPage (for negative tests/errors)
    public LoginPage clickLoginButtonForError() {
        click(LOGIN_BUTTON, "Click 'Login' button (expecting error)");
        return this;
    }

    // ✅ FIX: Added 'return this;' to fix void chaining error
    public LoginPage verifyErrorMessageDisplayed() {
        verifyDisplayed(ERROR_MESSAGE, "Invalid credentials error message is displayed");
        return this;
    }

    public String getErrorMessage() {
        return getText(ERROR_MESSAGE);
    }

    // ✅ FIX: Added 'return this;'
    public LoginPage verifyUsernameRequiredMessage() {
        verifyDisplayed(USERNAME_REQUIRED_MSG, "Username field shows 'Required' validation");
        return this;
    }

    // ✅ FIX: Added 'return this;'
    public LoginPage verifyPasswordRequiredMessage() {
        verifyDisplayed(PASSWORD_REQUIRED_MSG, "Password field shows 'Required' validation");
        return this;
    }

    // --- UI Validation Methods (Void is fine here, tested separately) ---
    public void verifyLogoIsDisplayed() {
        verifyDisplayed(LOGO, "OrangeHRM Logo is displayed on the Login page");
    }

    public void verifyLoginTitleIsDisplayed() {
        verifyDisplayed(LOGIN_TITLE, "'Login' title is displayed");
    }

    public void verifyForgotPasswordLinkIsDisplayed() {
        verifyDisplayed(FORGOT_PASSWORD_LINK, "'Forgot your password?' link is displayed");
    }

    public void verifyPasswordIsMasked() {
        try {
            WebElement passwordField = driver.findElement(PASSWORD_INPUT);
            String type = passwordField.getAttribute("type");
            if ("password".equalsIgnoreCase(type)) {
                logPass("✅ Password field is masked (type='password')");
            } else {
                logFailureWithScreenshot("❌ Password field is NOT masked! Type: " + type);
            }
        } catch (Exception e) {
            logFailureWithScreenshot("❌ Failed to check password masking: " + e.getMessage());
            throw e;
        }
    }

    public void clickForgotPassword() {
        click(FORGOT_PASSWORD_LINK, "Click 'Forgot your password?' link");
        verifyDisplayed(By.xpath("//h6[text()='Reset Password']"), "Reset Password page header is visible");
    }
}