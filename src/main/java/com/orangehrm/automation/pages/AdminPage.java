package com.orangehrm.automation.pages;

import com.orangehrm.automation.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class AdminPage extends BasePage {

    private static final By ADMIN_HEADER        = By.xpath("//h6[text()='Admin']");
    private static final By ADD_USER_BTN        = By.xpath("//button[text()=' Add ']");
    private static final By USERNAME_SEARCH_BOX = By.xpath("//label[text()='Username']/parent::div/following-sibling::div/input");
    private static final By SEARCH_BUTTON       = By.xpath("//button[@type='submit' and text()=' Search ']");
    private static final By TABLE_ROWS          = By.xpath("//div[@role='row']");

    // Add User Locators
    private static final By USER_ROLE_DROPDOWN  = By.xpath("//label[text()='User Role']/parent::div/following-sibling::div//div[@class='oxd-select-text-input']");
    private static final By STATUS_DROPDOWN     = By.xpath("//label[text()='Status']/parent::div/following-sibling::div//div[@class='oxd-select-text-input']");
    private static final By ADD_USERNAME_INPUT  = By.xpath("//label[text()='Username']/parent::div/following-sibling::div/input");
    private static final By ADD_PASSWORD_INPUT  = By.xpath("//label[text()='Password']/parent::div/following-sibling::div/input");
    private static final By CONFIRM_PASSWORD_INPUT = By.xpath("//label[text()='Confirm Password']/parent::div/following-sibling::div/input");
    private static final By SAVE_USER_BTN       = By.xpath("//button[text()=' Save ']");
    private static final By SUCCESS_TOAST_MSG   = By.xpath("//p[contains(@class,'oxd-text--toast-message')]");

    public AdminPage(WebDriver driver) {
        super(driver);
    }

    public AdminPage verifyAdminPageIsLoaded() {
        verifyDisplayed(ADMIN_HEADER, "Admin page header is visible");
        return this;
    }

    // --- Search User ---
    public AdminPage searchUser(String username) {
        type(USERNAME_SEARCH_BOX, username, "Enter username '" + username + "' in search box");
        click(SEARCH_BUTTON, "Click 'Search' button");
        return this;
    }

    public void verifySearchResultsAreDisplayed() {
        verifyDisplayed(TABLE_ROWS, "Search results table is displayed with records");
    }

    // --- Add User ---
    public AdminPage clickAddUser() {
        click(ADD_USER_BTN, "Click 'Add' button to create new user");
        return this;
    }

    public AdminPage fillUserDetails(String role, String status, String username, String password) {
        // Note: Dropdowns in OrangeHRM are custom, so we click then select text
        click(USER_ROLE_DROPDOWN, "Open User Role dropdown");
        click(By.xpath("//div[@role='listbox']//span[text()='" + role + "']"), "Select User Role: " + role);

        click(STATUS_DROPDOWN, "Open Status dropdown");
        click(By.xpath("//div[@role='listbox']//span[text()='" + status + "']"), "Select Status: " + status);

        type(ADD_USERNAME_INPUT, username, "Enter Username: " + username);
        type(ADD_PASSWORD_INPUT, password, "Enter Password");
        type(CONFIRM_PASSWORD_INPUT, password, "Confirm Password");

        return this;
    }

    public AdminPage clickSaveUser() {
        click(SAVE_USER_BTN, "Click 'Save' to create user");
        return this;
    }

    public void verifyUserAddedSuccessfully() {
        verifyDisplayed(SUCCESS_TOAST_MSG, "Success message displayed after creating user");
    }

    public AdminPage clickReset() {
        click(By.xpath("//button[text()=' Reset ']"), "Click 'Reset' button");
        return this;
    }

    public AdminPage verifyRequiredValidation() {
        verifyDisplayed(By.xpath("//span[text()='Required']"), "Required validation shown");
        return this;
    }

    public AdminPage verifyTableHeadersAreVisible() {
        verifyDisplayed(By.xpath("//div[@role='columnheader']"), "Table headers are visible");
        return this;
    }

    public AdminPage verifyAddButtonVisible() {
        verifyDisplayed(By.xpath("//button[text()=' Add ']"), "Add button is visible");
        return this;
    }
}