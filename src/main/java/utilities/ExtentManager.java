package utilities;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

/**
 * Configures and provides the singleton ExtentReports instance.
 */
public class ExtentManager {
    private static ExtentReports extent;

    public static synchronized ExtentReports getInstance() {
        if (extent == null) {
            try {
                Path outputDir = Paths.get("test-output");
                if (!Files.exists(outputDir)) {
                    Files.createDirectories(outputDir);
                }
            } catch (Exception ignored) {
            }

            ExtentSparkReporter sparkReporter = new ExtentSparkReporter("test-output/ExtentReport.html");
            sparkReporter.config().setTheme(Theme.STANDARD);
            sparkReporter.config().setDocumentTitle("ERPNext STQA Automation Report");
            sparkReporter.config().setReportName("ERPNext Selenium TestNG Execution");

            extent = new ExtentReports();
            extent.attachReporter(sparkReporter);
            extent.setSystemInfo("Application", "ERPNext Demo");
            extent.setSystemInfo("URL", ConfigReader.getBaseUrl());
            extent.setSystemInfo("OS", System.getProperty("os.name"));
            extent.setSystemInfo("Java Version", System.getProperty("java.version"));
        }
        return extent;
    }
}
