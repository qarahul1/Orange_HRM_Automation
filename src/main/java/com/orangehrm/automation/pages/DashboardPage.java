package com.orangehrm.automation.pages;

import com.orangehrm.automation.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class DashboardPage extends BasePage {

    private static final By DASHBOARD_HEADER    = By.xpath("//h6[text()='Dashboard']");
    private static final By USER_DROPDOWN       = By.xpath("//p[@class='oxd-userdropdown-name']");
    private static final By ADMIN_MENU          = By.xpath("//span[text()='Admin']");
    private static final By PIM_MENU            = By.xpath("//span[text()='PIM']");
    private static final By LEAVE_MENU          = By.xpath("//span[text()='Leave']");
    private static final By TIME_AT_WORK_WIDGET = By.xpath("//p[text()='Time at Work']");
    private static final By QUICK_LAUNCH_WIDGET = By.xpath("//p[text()='Quick Launch']");
    private static final By CLAIM_MENU          = By.xpath("//span[text()='Claim']");

    public DashboardPage(WebDriver driver) {
        super(driver);
    }

    public DashboardPage waitForDashboardToLoad() {
        verifyDisplayed(DASHBOARD_HEADER, "Dashboard is loaded successfully after login");
        return this;
    }

    public void verifyDashboardIsLoaded() {
        verifyDisplayed(DASHBOARD_HEADER, "Dashboard header is visible");
        verifyDisplayed(USER_DROPDOWN, "User dropdown is visible");
    }

    public void verifyDashboardWidgetsAreVisible() {
        verifyDisplayed(TIME_AT_WORK_WIDGET, "'Time at Work' widget is visible");
        verifyDisplayed(QUICK_LAUNCH_WIDGET, "'Quick Launch' widget is visible");
    }

    public AdminPage navigateToAdminModule() {
        click(ADMIN_MENU, "Click 'Admin' menu in sidebar");
        return new AdminPage(driver);
    }

    public PimPage navigateToPimModule() {
        click(PIM_MENU, "Click 'PIM' menu in sidebar");
        return new PimPage(driver);
    }

    public void navigateToLeaveModule() {
        click(LEAVE_MENU, "Click 'Leave' menu in sidebar");
        // Abhi ke liye simple verification
        verifyDisplayed(By.xpath("//h6[text()='Leave']"), "Leave page header is visible");
    }

    public ClaimPage navigateToClaimModule() {
        click(CLAIM_MENU, "Click 'Claim' menu in sidebar");
        return new ClaimPage(driver);
    }
}