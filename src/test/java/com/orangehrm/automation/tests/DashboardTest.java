package com.orangehrm.automation.tests;

import com.aventstack.extentreports.Status;
import com.orangehrm.automation.pages.DashboardPage;
import com.orangehrm.automation.reports.ExtentTestManager;
import org.testng.annotations.Test;

public class DashboardTest extends BaseTest {

    @Test(description = "TC-DASH-01 - Verify Dashboard widgets load")
    public void testDashboardWidgetsLoad() {
        ExtentTestManager.getTest().log(Status.INFO, "Starting: Dashboard widgets check");
        performLogin().verifyDashboardWidgetsAreVisible();
        ExtentTestManager.getTest().log(Status.PASS, "🎉 Widgets loaded");
    }

    @Test(description = "TC-DASH-02 - Verify Dashboard header visible")
    public void testDashboardHeaderVisible() {
        ExtentTestManager.getTest().log(Status.INFO, "Starting: Dashboard header check");
        performLogin().verifyDashboardIsLoaded();
        ExtentTestManager.getTest().log(Status.PASS, "🎉 Dashboard header visible");
    }

    @Test(description = "TC-DASH-03 - Navigate to Admin module")
    public void testNavigateToAdmin() {
        ExtentTestManager.getTest().log(Status.INFO, "Starting: Navigate to Admin");
        performLogin().navigateToAdminModule().verifyAdminPageIsLoaded();
        ExtentTestManager.getTest().log(Status.PASS, "🎉 Admin navigation successful");
    }

    @Test(description = "TC-DASH-04 - Navigate to PIM module")
    public void testNavigateToPim() {
        ExtentTestManager.getTest().log(Status.INFO, "Starting: Navigate to PIM");
        performLogin().navigateToPimModule().verifyPimPageIsLoaded();
        ExtentTestManager.getTest().log(Status.PASS, "🎉 PIM navigation successful");
    }

    @Test(description = "TC-DASH-05 - Navigate to Leave module")
    public void testNavigateToLeave() {
        ExtentTestManager.getTest().log(Status.INFO, "Starting: Navigate to Leave");
        performLogin().navigateToLeaveModule();
        ExtentTestManager.getTest().log(Status.PASS, "🎉 Leave navigation successful");
    }

    @Test(description = "TC-DASH-06 - Verify user dropdown is visible")
    public void testUserDropdownVisible() {
        ExtentTestManager.getTest().log(Status.INFO, "Starting: User dropdown visibility");
        DashboardPage dashboard = performLogin();
        dashboard.verifyDashboardIsLoaded(); // Includes dropdown check
        ExtentTestManager.getTest().log(Status.PASS, "🎉 User dropdown visible");
    }

    @Test(description = "TC-DASH-07 - Verify 'Time at Work' widget is displayed")
    public void testTimeAtWorkWidget() {
        ExtentTestManager.getTest().log(Status.INFO, "Starting: Time at Work widget");
        performLogin().verifyDashboardWidgetsAreVisible();
        ExtentTestManager.getTest().log(Status.PASS, "🎉 Time at Work widget displayed");
    }
}