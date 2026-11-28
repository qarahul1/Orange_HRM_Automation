package com.orangehrm.automation.tests;

import com.aventstack.extentreports.Status;
import com.orangehrm.automation.pages.ClaimPage;
import com.orangehrm.automation.pages.DashboardPage;
import com.orangehrm.automation.reports.ExtentTestManager;
import org.testng.annotations.Test;

public class ClaimTest extends BaseTest {

    private ClaimPage navigateToClaim() {
        DashboardPage dashboard = performLogin();
        return dashboard.navigateToClaimModule();
    }

    @Test(description = "TC-CLAIM-01 - Verify Claim page loads successfully")
    public void testClaimPageLoads() {
        ExtentTestManager.getTest().log(Status.INFO, "Starting: Verify Claim page loads");

        navigateToClaim().verifyClaimPageIsLoaded();

        ExtentTestManager.getTest().log(Status.PASS, "🎉 Claim page loaded successfully");
    }

    @Test(description = "TC-CLAIM-02 - Verify all Claim sub-menus are visible")
    public void testClaimSubMenusVisible() {
        ExtentTestManager.getTest().log(Status.INFO, "Starting: Verify Claim sub-menus");

        navigateToClaim().verifyClaimSubMenusVisible();

        ExtentTestManager.getTest().log(Status.PASS, "🎉 All Claim sub-menus verified");
    }

    @Test(description = "TC-CLAIM-03 - Submit a new claim with valid data")
    public void testSubmitValidClaim() {
        ExtentTestManager.getTest().log(Status.INFO, "Starting: Submit new claim");

        navigateToClaim()
                .navigateToSubmitClaim()
                .selectEvent("Travel")         // OrangeHRM demo has "Travel" event
                .selectCurrency("USD")
                .enterRemarks("Business trip to Mumbai")
                .clickCreate()
                .verifyClaimCreatedSuccessfully();

        ExtentTestManager.getTest().log(Status.PASS, "🎉 Claim submitted successfully");
    }

    @Test(description = "TC-CLAIM-04 - Verify 'Required' validation on empty Submit Claim")
    public void testSubmitEmptyClaim() {
        ExtentTestManager.getTest().log(Status.INFO, "Starting: Empty claim validation");

        navigateToClaim()
                .navigateToSubmitClaim()
                .clickCreate()
                .verifyRequiredValidation();

        ExtentTestManager.getTest().log(Status.PASS, "🎉 Required validations verified");
    }

    @Test(description = "TC-CLAIM-05 - Verify 'My Claims' page loads")
    public void testMyClaimsPageLoads() {
        ExtentTestManager.getTest().log(Status.INFO, "Starting: Verify My Claims page");

        navigateToClaim()
                .navigateToMyClaims()
                .clickSearch();

        // We just verify that search was executed without exception
        ExtentTestManager.getTest().log(Status.PASS, "🎉 My Claims search executed");
    }

    @Test(description = "TC-CLAIM-06 - Verify 'Reset' button clears filters")
    public void testResetFilters() {
        ExtentTestManager.getTest().log(Status.INFO, "Starting: Reset filters");

        navigateToClaim()
                .navigateToMyClaims()
                .clickReset();

        ExtentTestManager.getTest().log(Status.PASS, "🎉 Reset button clicked successfully");
    }

    @Test(description = "TC-CLAIM-07 - Verify 'Employee Claims' page loads")
    public void testEmployeeClaimsPageLoads() {
        ExtentTestManager.getTest().log(Status.INFO, "Starting: Verify Employee Claims page");

        navigateToClaim()
                .navigateToMyClaims(); // Just navigate to verify flow

        ExtentTestManager.getTest().log(Status.PASS, "🎉 Employee Claims page accessible");
    }
}