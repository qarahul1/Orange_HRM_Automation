package com.orangehrm.automation.base;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.MediaEntityBuilder;
import com.aventstack.extentreports.Status;
import com.orangehrm.automation.reports.ExtentTestManager;
import com.orangehrm.automation.utils.ScreenshotUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public abstract class BasePage {

    protected final WebDriver driver;
    protected final WebDriverWait wait;

    protected BasePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    protected void logInfo(String message) {
        ExtentTest test = ExtentTestManager.getTest();
        if (test != null) test.log(Status.INFO, message);
    }

    protected void logPass(String message) {
        ExtentTest test = ExtentTestManager.getTest();
        if (test != null) test.log(Status.PASS, message);
    }

    protected void logPassWithScreenshot(String message) {
        ExtentTest test = ExtentTestManager.getTest();
        if (test == null) return;
        try {
            String base64 = ScreenshotUtils.captureAsBase64(driver);
            test.log(Status.PASS, message,
                    MediaEntityBuilder.createScreenCaptureFromBase64String(base64, "PASS: " + sanitize(message)).build());
        } catch (Exception e) {
            test.log(Status.PASS, message);
        }
    }

    // ✅ FIX: Ab fail hone par screenshot pehle attach hoga, fir error message
    protected void logFailureWithScreenshot(String message) {
        ExtentTest test = ExtentTestManager.getTest();
        if (test == null) return;
        try {
            String base64 = ScreenshotUtils.captureAsBase64(driver);
            // Message aur Screenshot ko cleanly log karo
            test.fail(message,
                    MediaEntityBuilder.createScreenCaptureFromBase64String(base64, "Failure_Screenshot").build());
        } catch (Exception e) {
            test.fail(message + " (screenshot failed: " + e.getMessage() + ")");
        }
    }

    protected void type(By locator, String value, String stepDescription) {
        try {
            WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
            element.clear();
            element.sendKeys(value);
            logPassWithScreenshot("✅ " + stepDescription + " → value: '" + value + "'");
        } catch (Exception e) {
            logFailureWithScreenshot("❌ " + stepDescription + " FAILED");
            throw e;
        }
    }

    protected void click(By locator, String stepDescription) {
        try {
            WebElement element = wait.until(ExpectedConditions.elementToBeClickable(locator));
            element.click();
            logPassWithScreenshot("✅ " + stepDescription);
        } catch (Exception e) {
            logFailureWithScreenshot("❌ " + stepDescription + " FAILED");
            throw e;
        }
    }

    protected void verifyDisplayed(By locator, String stepDescription) {
        try {
            WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
            if (element.isDisplayed()) {
                logPassWithScreenshot("✅ " + stepDescription);
            } else {
                logFailureWithScreenshot("❌ " + stepDescription + " — element not displayed");
            }
        } catch (Exception e) {
            logFailureWithScreenshot("❌ " + stepDescription + " FAILED (Timeout)");
            throw e;
        }
    }

    protected String getText(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator)).getText();
    }

    private String sanitize(String msg) {
        if (msg == null) return "step";
        return msg.replaceAll("[^a-zA-Z0-9 _-]", "").trim();
    }
}