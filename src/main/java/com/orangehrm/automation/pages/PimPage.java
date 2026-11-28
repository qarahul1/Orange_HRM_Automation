package com.orangehrm.automation.pages;

import com.orangehrm.automation.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class PimPage extends BasePage {

    private static final By PIM_HEADER         = By.xpath("//h6[text()='PIM']");
    private static final By ADD_EMPLOYEE_BTN   = By.xpath("//a[text()='Add Employee']");
    private static final By EMPLOYEE_LIST_BTN  = By.xpath("//a[text()='Employee List']");

    // Add Employee Locators
    private static final By FIRST_NAME_INPUT   = By.name("firstName");
    private static final By LAST_NAME_INPUT    = By.name("lastName");
    private static final By SAVE_EMPLOYEE_BTN  = By.xpath("//button[text()=' Save ']");
    private static final By SUCCESS_TOAST_MSG  = By.xpath("//p[contains(@class,'oxd-text--toast-message')]");
    private static final By REQUIRED_MSG       = By.xpath("//span[text()='Required']");

    // Search Employee Locators
    private static final By SEARCH_EMPLOYEE_NAME = By.xpath("//label[text()='Employee Name']/parent::div/following-sibling::div//input");
    private static final By SEARCH_BTN           = By.xpath("//button[@type='submit' and text()=' Search ']");
    private static final By RESET_BTN            = By.xpath("//button[text()=' Reset ']");
    private static final By RECORDS_FOUND_TXT    = By.xpath("//span[contains(text(),'Records Found')]");
    private static final By NO_RECORDS_TXT       = By.xpath("//span[text()='No Records Found']");
    private static final By TABLE_HEADERS        = By.xpath("//div[@role='columnheader']");

    public PimPage(WebDriver driver) {
        super(driver);
    }

    public PimPage verifyPimPageIsLoaded() {
        verifyDisplayed(PIM_HEADER, "PIM page header is visible");
        return this;
    }

    public PimPage verifyTableHeadersAreVisible() {
        verifyDisplayed(TABLE_HEADERS, "Employee List table headers are visible");
        return this;
    }

    // --- Add Employee ---
    public PimPage clickAddEmployee() {
        click(ADD_EMPLOYEE_BTN, "Click 'Add Employee' button");
        return this;
    }

    public PimPage enterFirstName(String firstName) {
        type(FIRST_NAME_INPUT, firstName, "Enter First Name: " + firstName);
        return this;
    }

    public PimPage enterLastName(String lastName) {
        type(LAST_NAME_INPUT, lastName, "Enter Last Name: " + lastName);
        return this;
    }

    public PimPage clickSaveEmployee() {
        click(SAVE_EMPLOYEE_BTN, "Click 'Save' button to create employee");
        return this;
    }

    public void verifyEmployeeAddedSuccessfully() {
        verifyDisplayed(SUCCESS_TOAST_MSG, "Success toast message displayed after adding employee");
    }

    public void verifyRequiredValidationOnAddEmployee() {
        verifyDisplayed(REQUIRED_MSG, "'Required' validation shown for empty fields");
    }

    // --- Search Employee ---
    public PimPage navigateToEmployeeList() {
        click(EMPLOYEE_LIST_BTN, "Click 'Employee List' tab");
        return this;
    }

    public PimPage searchEmployeeByName(String name) {
        type(SEARCH_EMPLOYEE_NAME, name, "Enter employee name in search: " + name);
        click(SEARCH_BTN, "Click 'Search' button");
        return this;
    }

    public PimPage clickReset() {
        click(RESET_BTN, "Click 'Reset' button to clear search");
        return this;
    }

    public void verifyRecordsFound() {
        verifyDisplayed(RECORDS_FOUND_TXT, "Records found are displayed for the search query");
    }

    public void verifyNoRecordsFound() {
        verifyDisplayed(NO_RECORDS_TXT, "'No Records Found' message is displayed for invalid search");
    }
}