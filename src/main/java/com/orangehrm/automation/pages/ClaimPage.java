package com.orangehrm.automation.pages;

import com.orangehrm.automation.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;

public class ClaimPage extends BasePage {

    // Main Page Locators
    private static final By CLAIM_HEADER        = By.xpath("//h6[text()='Claim']");
    private static final By SUBMIT_CLAIM_BTN    = By.xpath("//a[text()='Submit Claim']");
    private static final By MY_CLAIMS_BTN       = By.xpath("//a[text()='My Claims']");
    private static final By EMPLOYEE_CLAIMS_BTN = By.xpath("//a[text()='Employee Claims']");

    // Submit Claim Locators
    private static final By EVENT_DROPDOWN      = By.xpath("//label[text()='Event']/parent::div/following-sibling::div//div[@class='oxd-select-text-input']");
    private static final By CURRENCY_DROPDOWN   = By.xpath("//label[text()='Currency']/parent::div/following-sibling::div//div[@class='oxd-select-text-input']");
    private static final By REMARKS_INPUT       = By.xpath("//label[text()='Remarks']/parent::div/following-sibling::div/textarea");
    private static final By CREATE_BTN          = By.xpath("//button[text()=' Create ']");
    private static final By SUCCESS_TOAST_MSG   = By.xpath("//p[contains(@class,'oxd-text--toast-message')]");
    private static final By REQUIRED_MSG        = By.xpath("//span[text()='Required']");

    // My Claims / Search Locators
    private static final By SEARCH_CLAIM_BTN    = By.xpath("//button[text()=' Search ']");
    private static final By RESET_BTN           = By.xpath("//button[text()=' Reset ']");
    private static final By NO_RECORDS_TXT      = By.xpath("//span[text()='No Records Found']");
    private static final By TABLE_ROWS          = By.xpath("//div[@role='row']");

    public ClaimPage(WebDriver driver) {
        super(driver);
    }

    public ClaimPage verifyClaimPageIsLoaded() {
        verifyDisplayed(CLAIM_HEADER, "Claim page header is visible");
        return this;
    }

    public ClaimPage verifyClaimSubMenusVisible() {
        verifyDisplayed(SUBMIT_CLAIM_BTN, "'Submit Claim' menu is visible");
        verifyDisplayed(MY_CLAIMS_BTN, "'My Claims' menu is visible");
        verifyDisplayed(EMPLOYEE_CLAIMS_BTN, "'Employee Claims' menu is visible");
        return this;
    }

    // --- Submit Claim ---
    public ClaimPage navigateToSubmitClaim() {
        click(SUBMIT_CLAIM_BTN, "Click 'Submit Claim' menu");
        return this;
    }

    public ClaimPage selectEvent(String eventName) {
        click(EVENT_DROPDOWN, "Open 'Event' dropdown");
        click(By.xpath("//div[@role='listbox']//span[text()='" + eventName + "']"), "Select Event: " + eventName);
        return this;
    }

    public ClaimPage selectCurrency(String currency) {
        click(CURRENCY_DROPDOWN, "Open 'Currency' dropdown");
        click(By.xpath("//div[@role='listbox']//span[text()='" + currency + "']"), "Select Currency: " + currency);
        return this;
    }

    public ClaimPage enterRemarks(String remarks) {
        type(REMARKS_INPUT, remarks, "Enter Remarks: " + remarks);
        return this;
    }

    public ClaimPage clickCreate() {
        click(CREATE_BTN, "Click 'Create' button");
        return this;
    }

    public void verifyClaimCreatedSuccessfully() {
        verifyDisplayed(SUCCESS_TOAST_MSG, "Success toast message displayed after creating claim");
    }

    public void verifyRequiredValidation() {
        verifyDisplayed(REQUIRED_MSG, "'Required' validation shown for empty fields");
    }

    // --- My Claims ---
    public ClaimPage navigateToMyClaims() {
        click(MY_CLAIMS_BTN, "Click 'My Claims' menu");
        return this;
    }

    public ClaimPage clickSearch() {
        click(SEARCH_CLAIM_BTN, "Click 'Search' button in claims");
        return this;
    }

    public ClaimPage clickReset() {
        click(RESET_BTN, "Click 'Reset' button");
        return this;
    }

    public void verifyNoRecordsFound() {
        verifyDisplayed(NO_RECORDS_TXT, "'No Records Found' message is displayed");
    }

    public void verifyClaimsTableHasRecords() {
        verifyDisplayed(TABLE_ROWS, "Claims table is displayed with records");
    }
}