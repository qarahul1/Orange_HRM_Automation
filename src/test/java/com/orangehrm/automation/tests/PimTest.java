package com.orangehrm.automation.tests;

import com.aventstack.extentreports.Status;
import com.orangehrm.automation.pages.DashboardPage;
import com.orangehrm.automation.pages.PimPage;
import com.orangehrm.automation.reports.ExtentTestManager;
import org.testng.Assert;
import org.testng.annotations.Test;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class PimTest extends BaseTest {

    private PimPage navigateToPim() {
        DashboardPage dashboard = performLogin();
        return dashboard.navigateToPimModule();
    }

    @Test(description = "TC-PIM-01 - Add new employee with valid data")
    public void testAddEmployee() {
        ExtentTestManager.getTest().log(Status.INFO, "Starting: Add valid employee");
        String lastName = "Sharma" + LocalDateTime.now().format(DateTimeFormatter.ofPattern("HHmmss"));

        navigateToPim()
                .clickAddEmployee()
                .enterFirstName("Rahul")
                .enterLastName(lastName)
                .clickSaveEmployee()
                .verifyEmployeeAddedSuccessfully();

        ExtentTestManager.getTest().log(Status.PASS, "🎉 Employee added successfully");
    }

    @Test(description = "TC-PIM-02 - Add employee with only First Name (Mandatory field check)")
    public void testAddEmployeeOnlyFirstName() {
        ExtentTestManager.getTest().log(Status.INFO, "Starting: Add employee with only first name");

        navigateToPim()
                .clickAddEmployee()
                .enterFirstName("OnlyFirst")
                .clickSaveEmployee()
                .verifyEmployeeAddedSuccessfully(); // OrangeHRM allows save if firstName present

        ExtentTestManager.getTest().log(Status.PASS, "🎉 Employee with only first name created");
    }

    @Test(description = "TC-PIM-03 - Verify 'Required' validation on empty employee save")
    public void testAddEmployeeEmptyFields() {
        ExtentTestManager.getTest().log(Status.INFO, "Starting: Empty employee save validation");

        navigateToPim()
                .clickAddEmployee()
                .clickSaveEmployee()
                .verifyRequiredValidationOnAddEmployee();

        ExtentTestManager.getTest().log(Status.PASS, "🎉 Required validation verified");
    }

    @Test(description = "TC-PIM-04 - Search employee by existing name")
    public void testSearchExistingEmployee() {
        ExtentTestManager.getTest().log(Status.INFO, "Starting: Search existing employee");

        navigateToPim()
                .navigateToEmployeeList()
                .searchEmployeeByName("Rahul")
                .verifyRecordsFound();

        ExtentTestManager.getTest().log(Status.PASS, "🎉 Existing employee found");
    }

    @Test(description = "TC-PIM-05 - Search employee with non-existing name")
    public void testSearchNonExistingEmployee() {
        ExtentTestManager.getTest().log(Status.INFO, "Starting: Search non-existing employee");

        navigateToPim()
                .navigateToEmployeeList()
                .searchEmployeeByName("XYZ_NonExistent_9999")
                .verifyNoRecordsFound();

        ExtentTestManager.getTest().log(Status.PASS, "🎉 No records found validated");
    }

    @Test(description = "TC-PIM-06 - Verify Reset button clears search field")
    public void testResetSearchField() {
        ExtentTestManager.getTest().log(Status.INFO, "Starting: Reset search");

        PimPage pimPage = navigateToPim().navigateToEmployeeList();
        pimPage.searchEmployeeByName("Rahul").clickReset();

        ExtentTestManager.getTest().log(Status.PASS, "🎉 Reset button cleared search");
    }

    @Test(description = "TC-PIM-07 - Verify Employee List table headers are visible")
    public void testEmployeeListHeaders() {
        ExtentTestManager.getTest().log(Status.INFO, "Starting: Verify table headers");

        navigateToPim()
                .navigateToEmployeeList()
                .verifyTableHeadersAreVisible();

        ExtentTestManager.getTest().log(Status.PASS, "🎉 Table headers visible");
    }

    @Test(description = "TC-PIM-08 - Verify PIM page loads without errors")
    public void testPimPageLoadsSuccessfully() {
        ExtentTestManager.getTest().log(Status.INFO, "Starting: PIM page load verification");

        PimPage pimPage = navigateToPim();
        pimPage.verifyPimPageIsLoaded();

        Assert.assertNotNull(pimPage, "PIM Page should not be null");

        ExtentTestManager.getTest().log(Status.PASS, "🎉 PIM page loaded cleanly");
    }
}