package com.orangehrm.automation.tests;

import com.aventstack.extentreports.Status;
import com.orangehrm.automation.base.DriverManager;
import com.orangehrm.automation.pages.DashboardPage;
import com.orangehrm.automation.pages.LoginPage;
import com.orangehrm.automation.reports.ExtentTestManager;
import com.orangehrm.automation.utils.ConfigManager;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public abstract class BaseTest {

    protected LoginPage loginPage;

    @BeforeMethod(alwaysRun = true)
    public void setUp() {
        DriverManager.initDriver();
        loginPage = new LoginPage(DriverManager.getDriver());
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        DriverManager.quitDriver();
    }

    protected DashboardPage performLogin() {
        ExtentTestManager.getTest().log(Status.INFO, "🔐 Logging in with valid credentials...");

        String username = ConfigManager.getInstance().getProperty("username");
        String password = ConfigManager.getInstance().getProperty("password");

        return loginPage
                .enterUsername(username)
                .enterPassword(password)
                .clickLoginButton()
                .waitForDashboardToLoad();
    }
}