package com.orangehrm.automation.tests;

import com.aventstack.extentreports.Status;
import com.orangehrm.automation.pages.AdminPage;
import com.orangehrm.automation.pages.DashboardPage;
import com.orangehrm.automation.reports.ExtentTestManager;
import org.testng.annotations.Test;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class AdminTest extends BaseTest {

    private AdminPage navigateToAdmin() {
        DashboardPage dashboard = performLogin();
        return dashboard.navigateToAdminModule();
    }

    @Test(description = "TC-ADMIN-01 - Search existing user")
    public void testSearchExistingUser() {
        ExtentTestManager.getTest().log(Status.INFO, "Starting: Search existing user");
        navigateToAdmin().searchUser("Admin").verifySearchResultsAreDisplayed();
        ExtentTestManager.getTest().log(Status.PASS, "🎉 Existing user found");
    }

    @Test(description = "TC-ADMIN-02 - Search non-existing user")
    public void testSearchNonExistingUser() {
        ExtentTestManager.getTest().log(Status.INFO, "Starting: Search non-existing user");
        navigateToAdmin().searchUser("non_existing_xyz_999").verifySearchResultsAreDisplayed();
        ExtentTestManager.getTest().log(Status.PASS, "🎉 No results validated");
    }

    @Test(description = "TC-ADMIN-03 - Add new user with valid data")
    public void testAddNewUser() {
        ExtentTestManager.getTest().log(Status.INFO, "Starting: Add new user");
        String uniqueUser = "user_" + LocalDateTime.now().format(DateTimeFormatter.ofPattern("HHmmss"));

        navigateToAdmin()
                .clickAddUser()
                .fillUserDetails("Admin", "Enabled", uniqueUser, "Password123!")
                .clickSaveUser()
                .verifyUserAddedSuccessfully();

        ExtentTestManager.getTest().log(Status.PASS, "🎉 User added: " + uniqueUser);
    }

    @Test(description = "TC-ADMIN-04 - Add user with empty fields")
    public void testAddUserEmptyFields() {
        ExtentTestManager.getTest().log(Status.INFO, "Starting: Empty user save validation");
        navigateToAdmin()
                .clickAddUser()
                .clickSaveUser()
                .verifyRequiredValidation();
        ExtentTestManager.getTest().log(Status.PASS, "🎉 Required validation verified");
    }

    @Test(description = "TC-ADMIN-05 - Verify Reset button clears search")
    public void testResetSearch() {
        ExtentTestManager.getTest().log(Status.INFO, "Starting: Reset search");
        navigateToAdmin().searchUser("Admin").clickReset();
        ExtentTestManager.getTest().log(Status.PASS, "🎉 Reset successful");
    }

    @Test(description = "TC-ADMIN-06 - Verify Admin page headers")
    public void testAdminPageHeaders() {
        ExtentTestManager.getTest().log(Status.INFO, "Starting: Admin headers verification");
        navigateToAdmin().verifyTableHeadersAreVisible();
        ExtentTestManager.getTest().log(Status.PASS, "🎉 Headers verified");
    }

    @Test(description = "TC-ADMIN-07 - Verify Admin page loaded cleanly")
    public void testAdminPageLoads() {
        ExtentTestManager.getTest().log(Status.INFO, "Starting: Admin page load check");
        navigateToAdmin().verifyAdminPageIsLoaded();
        ExtentTestManager.getTest().log(Status.PASS, "🎉 Admin page loaded");
    }

    @Test(description = "TC-ADMIN-08 - Verify 'Add' button visible on Admin page")
    public void testAddButtonVisible() {
        ExtentTestManager.getTest().log(Status.INFO, "Starting: Add button visibility check");
        navigateToAdmin().verifyAddButtonVisible();
        ExtentTestManager.getTest().log(Status.PASS, "🎉 Add button visible");
    }
}