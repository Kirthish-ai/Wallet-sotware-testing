package com.expensetracker.tests;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;
import com.expensetracker.utils.DriverManager;
import com.expensetracker.utils.ExtentManager;
import com.expensetracker.utils.ScreenshotUtil;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.testng.ITestResult;
import org.testng.annotations.*;

/**
 * Base Test class for all test classes
 */
public class BaseTest {
    protected WebDriver driver;
    protected ExtentTest test;
    protected static final Logger logger = LogManager.getLogger(BaseTest.class);
    
    // Test Data
    protected static final String BASE_URL = "http://localhost:3000";
    protected static final String BROWSER = "chrome";
    
    // Pre-configured user credentials
    protected static final String VALID_EMAIL = "kirthishshetty@gmail.com";
    protected static final String VALID_PASSWORD = "Kir@9560";
    protected static final String VALID_USERNAME = "Kirthish";

    @BeforeSuite
    public void setupSuite() {
        logger.info("============================================");
        logger.info("Test Suite Execution Started");
        logger.info("============================================");
        ExtentManager.createInstance();
    }

    @BeforeClass
    public void setupClass() {
        logger.info("Setting up test class: " + this.getClass().getSimpleName());
    }

    @BeforeMethod
    public void setup(ITestResult result) {
        logger.info("============================================");
        logger.info("Starting test: " + result.getMethod().getMethodName());
        logger.info("============================================");
        
        // Initialize driver
        driver = DriverManager.getDriver(BROWSER);
        
        // Create extent test
        String testName = result.getMethod().getMethodName();
        String description = result.getMethod().getDescription();
        test = ExtentManager.createTest(testName, description != null ? description : "");
        
        test.log(Status.INFO, "Browser launched: " + BROWSER);
        test.log(Status.INFO, "Navigating to: " + BASE_URL);
    }

    @AfterMethod
    public void tearDown(ITestResult result) {
        if (result.getStatus() == ITestResult.FAILURE) {
            test.log(Status.FAIL, MarkupHelper.createLabel(result.getName() + " - Test Case Failed", ExtentColor.RED));
            test.log(Status.FAIL, "Test Failed: " + result.getThrowable());
            
            // Capture screenshot on failure
            String screenshotPath = ScreenshotUtil.captureScreenshotOnFailure(driver, result.getName());
            if (screenshotPath != null) {
                try {
                    test.addScreenCaptureFromPath(ScreenshotUtil.getAbsolutePath(screenshotPath));
                } catch (Exception e) {
                    logger.error("Failed to attach screenshot to report: " + e.getMessage());
                }
            }
            logger.error("Test Failed: " + result.getName());
            
        } else if (result.getStatus() == ITestResult.SUCCESS) {
            test.log(Status.PASS, MarkupHelper.createLabel(result.getName() + " - Test Case Passed", ExtentColor.GREEN));
            
            // Capture screenshot on success
            String screenshotPath = ScreenshotUtil.captureScreenshot(driver, result.getName() + "_PASSED");
            if (screenshotPath != null) {
                try {
                    test.addScreenCaptureFromPath(ScreenshotUtil.getAbsolutePath(screenshotPath));
                } catch (Exception e) {
                    logger.error("Failed to attach screenshot to report: " + e.getMessage());
                }
            }
            logger.info("Test Passed: " + result.getName());
            
        } else if (result.getStatus() == ITestResult.SKIP) {
            test.log(Status.SKIP, MarkupHelper.createLabel(result.getName() + " - Test Case Skipped", ExtentColor.ORANGE));
            logger.warn("Test Skipped: " + result.getName());
        }
        
        // Close browser
        DriverManager.quitDriver();
        logger.info("Browser closed for test: " + result.getName());
        logger.info("============================================");
    }

    @AfterClass
    public void tearDownClass() {
        logger.info("Completed test class: " + this.getClass().getSimpleName());
    }

    @AfterSuite
    public void tearDownSuite() {
        ExtentManager.flush();
        logger.info("============================================");
        logger.info("Test Suite Execution Completed");
        logger.info("Report generated at: " + ExtentManager.getReportPath());
        logger.info("============================================");
    }
}
