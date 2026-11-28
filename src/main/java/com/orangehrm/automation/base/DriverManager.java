package com.orangehrm.automation.base;

import com.orangehrm.automation.utils.ConfigManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

import java.time.Duration;

public final class DriverManager {

    private static final ThreadLocal<WebDriver> DRIVER_THREAD_LOCAL = new ThreadLocal<>();

    private DriverManager() {
    }

    public static WebDriver getDriver() {
        WebDriver driver = DRIVER_THREAD_LOCAL.get();
        if (driver == null) {
            throw new IllegalStateException("WebDriver not initialized. Call initDriver() first.");
        }
        return driver;
    }

    public static void initDriver() {
        String browser = ConfigManager.getInstance().getProperty("browser").toLowerCase();
        // ✅ Read headless flag from config
        boolean isHeadless = Boolean.parseBoolean(
                ConfigManager.getInstance().getProperty("headless", "false"));

        switch (browser) {
            case "chrome" -> DRIVER_THREAD_LOCAL.set(createChromeDriver(isHeadless));
            case "firefox" -> DRIVER_THREAD_LOCAL.set(createFirefoxDriver(isHeadless));
            case "edge" -> DRIVER_THREAD_LOCAL.set(createEdgeDriver(isHeadless));
            default -> throw new IllegalArgumentException("Unsupported browser: " + browser);
        }

        configureTimeouts();
        getDriver().manage().deleteAllCookies();
        getDriver().get(ConfigManager.getInstance().getProperty("url"));
    }

    private static WebDriver createChromeDriver(boolean isHeadless) {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--disable-notifications");
        options.addArguments("--disable-popup-blocking");

        // ✅ If headless, add required args
        if (isHeadless) {
            options.addArguments("--headless=new"); // New headless mode (Chrome 109+)
            options.addArguments("--window-size=1920,1080"); // Required in headless
            options.addArguments("--no-sandbox"); // For Linux CI
            options.addArguments("--disable-dev-shm-usage"); // For Docker CI
        } else {
            options.addArguments("--start-maximized"); // Only in normal mode
        }

        return new ChromeDriver(options);
    }

    private static WebDriver createFirefoxDriver(boolean isHeadless) {
        FirefoxOptions options = new FirefoxOptions();
        if (isHeadless) {
            options.addArguments("-headless");
            options.addArguments("--width=1920", "--height=1080");
        }
        return new FirefoxDriver(options);
    }

    private static WebDriver createEdgeDriver(boolean isHeadless) {
        EdgeOptions options = new EdgeOptions();
        if (isHeadless) {
            options.addArguments("--headless=new");
            options.addArguments("--window-size=1920,1080");
        } else {
            options.addArguments("--start-maximized");
        }
        return new EdgeDriver(options);
    }

    private static void configureTimeouts() {
        int implicitWait = ConfigManager.getInstance().getIntProperty("implicitWait");
        int pageLoadTimeout = ConfigManager.getInstance().getIntProperty("pageLoadTimeout");
        getDriver().manage().timeouts().implicitlyWait(Duration.ofSeconds(implicitWait));
        getDriver().manage().timeouts().pageLoadTimeout(Duration.ofSeconds(pageLoadTimeout));
    }

    public static void quitDriver() {
        if (DRIVER_THREAD_LOCAL.get() != null) {
            try {
                DRIVER_THREAD_LOCAL.get().quit();
            } finally {
                DRIVER_THREAD_LOCAL.remove();
            }
        }
    }
}