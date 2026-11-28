package com.orangehrm.automation.tests;

import com.aventstack.extentreports.Status;
import com.orangehrm.automation.listeners.TestListener;
import com.orangehrm.automation.reports.ExtentTestManager;
import com.orangehrm.automation.utils.ConfigManager;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

@Listeners(TestListener.class)
public class LoginTest extends BaseTest {

    @Test(priority = 1, description = "TC-LOGIN-01 - Login with valid credentials")
    public void testValidLogin() {
        ExtentTestManager.getTest().log(Status.INFO, "Starting test: Valid login");
        String username = ConfigManager.getInstance().getProperty("username");
        String password = ConfigManager.getInstance().getProperty("password");

        loginPage.enterUsername(username)
                .enterPassword(password)
                .clickLoginButton()
                .waitForDashboardToLoad();

        ExtentTestManager.getTest().log(Status.PASS, "🎉 Valid login successful");
    }

    @Test(priority = 2, description = "TC-LOGIN-02 - Login with invalid username")
    public void testInvalidUsername() {
        ExtentTestManager.getTest().log(Status.INFO, "Starting test: Invalid username");
        loginPage.enterUsername("WrongUser123")
                .enterPassword("admin123")
                .clickLoginButtonForError()
                .verifyErrorMessageDisplayed(); // Ab yeh kaam karega

        Assert.assertTrue(loginPage.getErrorMessage().contains("Invalid credentials"));
        ExtentTestManager.getTest().log(Status.PASS, "🎉 Invalid username handled correctly");
    }

    @Test(priority = 3, description = "TC-LOGIN-03 - Login with invalid password")
    public void testInvalidPassword() {
        ExtentTestManager.getTest().log(Status.INFO, "Starting test: Invalid password");
        loginPage.enterUsername("Admin")
                .enterPassword("WrongPass123")
                .clickLoginButtonForError()
                .verifyErrorMessageDisplayed(); // Ab yeh kaam karega

        Assert.assertTrue(loginPage.getErrorMessage().contains("Invalid credentials"));
        ExtentTestManager.getTest().log(Status.PASS, "🎉 Invalid password handled correctly");
    }

    @Test(priority = 4, description = "TC-LOGIN-04 - Login with both invalid credentials")
    public void testBothInvalidCredentials() {
        ExtentTestManager.getTest().log(Status.INFO, "Starting test: Both invalid");
        loginPage.enterUsername("WrongUser")
                .enterPassword("WrongPass")
                .clickLoginButtonForError()
                .verifyErrorMessageDisplayed();

        ExtentTestManager.getTest().log(Status.PASS, "🎉 Both invalid handled correctly");
    }

    @Test(priority = 5, description = "TC-LOGIN-05 - Verify empty fields 'Required' validation")
    public void testEmptyFieldsValidation() {
        ExtentTestManager.getTest().log(Status.INFO, "Starting test: Empty fields validation");
        loginPage.clickLoginButtonForError()
                .verifyUsernameRequiredMessage()
                .verifyPasswordRequiredMessage();

        ExtentTestManager.getTest().log(Status.PASS, "🎉 Required validations verified");
    }

    @Test(priority = 6, description = "TC-LOGIN-06 - Login with username only")
    public void testUsernameOnly() {
        ExtentTestManager.getTest().log(Status.INFO, "Starting test: Username only");
        loginPage.enterUsername("Admin")
                .clickLoginButtonForError()
                .verifyPasswordRequiredMessage();

        ExtentTestManager.getTest().log(Status.PASS, "🎉 Password required validation verified");
    }

    @Test(priority = 7, description = "TC-LOGIN-07 - Login with password only")
    public void testPasswordOnly() {
        ExtentTestManager.getTest().log(Status.INFO, "Starting test: Password only");
        loginPage.enterPassword("admin123")
                .clickLoginButtonForError()
                .verifyUsernameRequiredMessage();

        ExtentTestManager.getTest().log(Status.PASS, "🎉 Username required validation verified");
    }

    @Test(priority = 8, description = "TC-LOGIN-08 - Login with blank spaces")
    public void testBlankSpaces() {
        ExtentTestManager.getTest().log(Status.INFO, "Starting test: Blank spaces");
        loginPage.enterUsername("   ")
                .enterPassword("   ")
                .clickLoginButtonForError()
                .verifyUsernameRequiredMessage();

        ExtentTestManager.getTest().log(Status.PASS, "🎉 Blank spaces handled correctly");
    }

    @Test(priority = 9, description = "TC-LOGIN-09 - Verify UI elements (Logo, Title, Forgot link)")
    public void testUIElements() {
        ExtentTestManager.getTest().log(Status.INFO, "Starting test: UI Elements verification");
        // Yahan chaining nahi ki kyunki yeh methods void hain
        loginPage.verifyLogoIsDisplayed();
        loginPage.verifyLoginTitleIsDisplayed();
        loginPage.verifyForgotPasswordLinkIsDisplayed();

        ExtentTestManager.getTest().log(Status.PASS, "🎉 All UI elements verified");
    }

    @Test(priority = 10, description = "TC-LOGIN-10 - Verify password field is masked")
    public void testPasswordMasking() {
        ExtentTestManager.getTest().log(Status.INFO, "Starting test: Password masking check");
        loginPage.verifyPasswordIsMasked();
        ExtentTestManager.getTest().log(Status.PASS, "🎉 Password masking verified");
    }

    @Test(priority = 11, description = "TC-LOGIN-11 - Verify 'Forgot Password' link works")
    public void testForgotPasswordLink() {
        ExtentTestManager.getTest().log(Status.INFO, "Starting test: Forgot password navigation");
        // Yahan bhi chaining nahi ki kyunki clickForgotPassword() void hai
        loginPage.clickForgotPassword();
        ExtentTestManager.getTest().log(Status.PASS, "🎉 Forgot password page loaded");
    }

    @Test(priority = 12, description = "TC-LOGIN-12 - Login with SQL Injection payload (Security)")
    public void testSqlInjection() {
        ExtentTestManager.getTest().log(Status.INFO, "Starting test: SQL Injection check");
        String sqlInjection = "' OR '1'='1";

        loginPage.enterUsername(sqlInjection)
                .enterPassword(sqlInjection)
                .clickLoginButtonForError()
                .verifyErrorMessageDisplayed(); // Ab yeh kaam karega

        ExtentTestManager.getTest().log(Status.PASS, "🎉 SQL Injection was blocked correctly");
    }
}