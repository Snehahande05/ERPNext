package listeners;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import utilities.DriverFactory;
import utilities.ExtentManager;
import utilities.ScreenshotUtil;

/**
 * TestNG Listener for Extent Reports, Log4j2 logging, and automatic failure screenshots.
 */
public class TestListener implements ITestListener {
    private static final Logger logger = LogManager.getLogger(TestListener.class);
    private static final ExtentReports extent = ExtentManager.getInstance();
    private static final ThreadLocal<ExtentTest> testThreadLocal = new ThreadLocal<>();

    @Override
    public void onTestStart(ITestResult result) {
        String testName = result.getMethod().getMethodName();
        String description = result.getMethod().getDescription();
        logger.info("========== STARTING TEST: {} ==========", testName);
        ExtentTest test = extent.createTest(testName, description != null ? description : "");
        testThreadLocal.set(test);
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        String testName = result.getMethod().getMethodName();
        logger.info("PASSED: {}", testName);
        testThreadLocal.get().log(Status.PASS, "Test passed successfully.");
    }

    @Override
    public void onTestFailure(ITestResult result) {
        String testName = result.getMethod().getMethodName();
        logger.error("FAILED: {} - {}", testName, result.getThrowable().getMessage());
        ExtentTest test = testThreadLocal.get();
        test.log(Status.FAIL, "Test failed: " + result.getThrowable());

        WebDriver driver = DriverFactory.getDriver();
        String screenshotPath = ScreenshotUtil.captureScreenshot(driver, testName);
        if (screenshotPath != null) {
            test.addScreenCaptureFromPath(screenshotPath);
        }
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        String testName = result.getMethod().getMethodName();
        String reason = result.getThrowable() != null ? result.getThrowable().getMessage() : "Skipped";
        logger.warn("SKIPPED: {} - {}", testName, reason);
        testThreadLocal.get().log(Status.SKIP, "Test skipped: " + reason);
    }

    @Override
    public void onFinish(ITestContext context) {
        logger.info("Flushing ExtentReports to test-output/ExtentReport.html");
        extent.flush();
    }
}
