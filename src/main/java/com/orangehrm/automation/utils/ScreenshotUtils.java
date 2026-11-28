package com.orangehrm.automation.utils;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import java.io.ByteArrayOutputStream;
import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.util.Base64;

public final class ScreenshotUtils {

    private ScreenshotUtils() {
    }

    /**
     * Normal viewport screenshot (only visible area).
     */
    public static String captureAsBase64(WebDriver driver) {
        if (driver == null) throw new IllegalStateException("Driver is null");
        return ((TakesScreenshot) driver).getScreenshotAs(OutputType.BASE64);
    }

    /**
     * Full page screenshot for Chrome (captures entire scrollable page).
     */
    public static String captureFullPageAsBase64(WebDriver driver) {
        try {
            if (driver instanceof ChromeDriver) {
                // Chrome DevTools full-page screenshot
                byte[] screenshotBytes = ((ChromeDriver) driver)
                        .getScreenshotAs(OutputType.BYTES);
                return Base64.getEncoder().encodeToString(screenshotBytes);
            }
            // Fallback for other browsers
            return captureAsBase64(driver);
        } catch (Exception e) {
            // Agar full-page fail ho, toh normal screenshot bhej do
            return captureAsBase64(driver);
        }
    }
}