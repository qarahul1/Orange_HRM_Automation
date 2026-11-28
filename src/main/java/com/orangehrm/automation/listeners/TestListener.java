package com.orangehrm.automation.listeners;

import com.aventstack.extentreports.*;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import com.orangehrm.automation.base.DriverManager;
import com.orangehrm.automation.reports.ExtentTestManager;
import com.orangehrm.automation.utils.ScreenshotUtils;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

public class TestListener implements ITestListener {

    private static ExtentReports extentReports;
    private static final Map<String, ExtentTest> classParentMap = java.util.Collections.synchronizedMap(new HashMap<>());

    @Override
    public void onStart(ITestContext context) {
        String timestamp = new SimpleDateFormat("yyyy-MM-dd_HH-mm-ss").format(new Date());
        String reportFilePath = "reports/ExtentReport_" + timestamp + ".html";

        ExtentSparkReporter sparkReporter = new ExtentSparkReporter(reportFilePath);
        sparkReporter.config().setTheme(Theme.STANDARD); // STANDARD theme clean hoti hai
        sparkReporter.config().setDocumentTitle("OrangeHRM Automation Report");
        sparkReporter.config().setReportName("Class-wise Test Execution Report");
        sparkReporter.config().setTimelineEnabled(true);
        sparkReporter.config().setCss(".test-content .col-md-3 { width: 20%; }"); // Text area thoda bada kiya

        extentReports = new ExtentReports();
        extentReports.attachReporter(sparkReporter);
        extentReports.setSystemInfo("OS", System.getProperty("os.name"));
        extentReports.setSystemInfo("Browser", "Chrome (Headless)");
        extentReports.setSystemInfo("Environment", "Demo");
    }

    @Override
    public void onTestStart(ITestResult result) {
        String className = result.getTestClass().getRealClass().getSimpleName();
        if (!classParentMap.containsKey(className)) {
            classParentMap.put(className, extentReports.createTest(className, "Test execution for " + className));
        }
        ExtentTest childTest = classParentMap.get(className)
                .createNode(result.getMethod().getMethodName(), result.getMethod().getDescription());
        ExtentTestManager.setTest(childTest);
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        ExtentTest test = ExtentTestManager.getTest();
        if (test != null) {
            test.log(Status.PASS, "Test PASSED ✅",
                    MediaEntityBuilder.createScreenCaptureFromBase64String(
                            ScreenshotUtils.captureAsBase64(DriverManager.getDriver()),
                            "Final_Pass_State").build());
        }
    }

    @Override
    public void onTestFailure(ITestResult result) {
        ExtentTest test = ExtentTestManager.getTest();
        if (test == null) return;

        // ✅ FIX: Stack trace ki jagah sirf error message dikhao
        String errorMessage = result.getThrowable() != null ? result.getThrowable().getMessage() : "Unknown Error";
        // Agar message bahut lamba hai toh cut kar do
        if (errorMessage.length() > 200) {
            errorMessage = errorMessage.substring(0, 200) + "... (Check logs for full trace)";
        }

        test.log(Status.FAIL, "Test FAILED ❌ Reason: " + errorMessage);

        try {
            String base64 = ScreenshotUtils.captureFullPageAsBase64(DriverManager.getDriver());
            test.fail("Final Failure Snapshot (Full Page)",
                    MediaEntityBuilder.createScreenCaptureFromBase64String(base64, "Final_Failure_Screenshot").build());
        } catch (Exception e) {
            test.warning("Could not capture final screenshot: " + e.getMessage());
        }
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        ExtentTest test = ExtentTestManager.getTest();
        if (test != null) test.log(Status.SKIP, "Test SKIPPED ⚠️");
    }

    @Override
    public void onFinish(ITestContext context) {
        if (extentReports != null) extentReports.flush();
        ExtentTestManager.unload();
    }
}