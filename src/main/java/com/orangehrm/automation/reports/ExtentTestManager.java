package com.orangehrm.automation.reports;

import com.aventstack.extentreports.ExtentTest;

/**
 * Thread-safe manager for ExtentTest instances.
 * Ensures each thread has its own test context during parallel runs.
 */
public final class ExtentTestManager {

    private static final ThreadLocal<ExtentTest> EXTENT_TEST_THREAD_LOCAL = new ThreadLocal<>();

    private ExtentTestManager() {
        // Utility class — prevent instantiation
    }

    public static ExtentTest getTest() {
        ExtentTest test = EXTENT_TEST_THREAD_LOCAL.get();
        if (test == null) {
            throw new IllegalStateException("ExtentTest not initialized for current thread");
        }
        return test;
    }

    public static void setTest(ExtentTest extentTest) {
        EXTENT_TEST_THREAD_LOCAL.set(extentTest);
    }

    public static void unload() {
        EXTENT_TEST_THREAD_LOCAL.remove();
    }
}