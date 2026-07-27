package Utilities;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

import com.aventstack.extentreports.*;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import TestBase.BaseClass;

public class ReportManagement implements ITestListener {

    private ExtentSparkReporter sparkReporter;
    private ExtentReports extent;
    private ExtentTest test;
    private String repName;

    // 🆕 Add this static variable to store per-run screenshot folder path
    public static String screenshotRunFolder;

    @Override
    public void onStart(ITestContext context) {
        String timestamp = new SimpleDateFormat("yyyy.MM.dd.HH.mm.ss").format(new Date());
        repName = "Test-Report-" + timestamp + ".html";

        String reportDir = System.getProperty("user.dir") + File.separator + "Reports";
        String reportPath = reportDir + File.separator + repName;

        // 🆕 Create a dedicated subfolder for screenshots for this run
        String screenshotBaseDir = System.getProperty("user.dir") + File.separator + "Screenshots";
        screenshotRunFolder = screenshotBaseDir + File.separator + "Run_" + timestamp;

        File screenshotFolder = new File(screenshotRunFolder);
        if (!screenshotFolder.exists()) {
            screenshotFolder.mkdirs();
            System.out.println("📂 Created screenshot folder: " + screenshotRunFolder);
        }

        sparkReporter = new ExtentSparkReporter(reportPath);
        sparkReporter.config().setDocumentTitle("Automation Test Report");
        sparkReporter.config().setReportName("Functional Test Execution");
        sparkReporter.config().setTheme(Theme.DARK);

        extent = new ExtentReports();
        extent.attachReporter(sparkReporter);

        extent.setSystemInfo("Project Name", "MPN");
        extent.setSystemInfo("Environment", "QA");
        extent.setSystemInfo("User", System.getProperty("user.name"));
        extent.setSystemInfo("OS", System.getProperty("os.name"));
        extent.setSystemInfo("Browser", "Chrome");
    }

    @Override
    public void onTestStart(ITestResult result) {
        test = extent.createTest(result.getMethod().getMethodName())
                     .assignCategory(result.getTestClass().getName());
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        test.log(Status.PASS, result.getName() + " passed successfully ");
    }

    @Override
    public void onTestFailure(ITestResult result) {
        test.log(Status.FAIL, result.getName() + " failed ❌");
        if (result.getThrowable() != null) {
            test.log(Status.INFO, result.getThrowable().getMessage());
        }

        try {
            BaseClass base = (BaseClass) result.getInstance();

            // 🆕 Pass the run folder path to BaseClass for storing screenshot
            String imgPath = base.captureScreenshot(result.getName(), screenshotRunFolder);

            if (imgPath != null) {
                test.addScreenCaptureFromPath(imgPath, "Failure Screenshot");
                System.out.println(" Screenshot attached to report: " + imgPath);
            } else {
                System.out.println(" Screenshot path was null for test: " + result.getName());
            }
        } catch (Exception e) {
            System.out.println("❌ Unable to attach screenshot: " + e.getMessage());
        }
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        test.log(Status.SKIP, result.getName() + " was skipped ⚠️");
        if (result.getThrowable() != null) {
            test.log(Status.INFO, result.getThrowable().getMessage());
        }
    }


    @Override
    public void onFinish(ITestContext context) {
        extent.flush();

        try {
            String reportPath = System.getProperty("user.dir")
                    + File.separator + "Reports"
                    + File.separator + repName;

            File extentReport = new File(reportPath);

            if (extentReport.exists()) {

                // 🔥 FORCE OPEN IN CHROME (Windows)
                String chromePath = "C:\\Program Files\\Google\\Chrome\\Application\\chrome.exe";

                Runtime.getRuntime().exec(
                        new String[]{chromePath, extentReport.getAbsolutePath()}
                );

                System.out.println("🌐 Report opened in Chrome: " + reportPath);

            } else {
                System.out.println("⚠️ Report file not found: " + reportPath);
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}