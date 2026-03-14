package api.utilities;

import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.*;
import com.aventstack.extentreports.markuputils.*;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class ExtentListenerClass implements ITestListener {

    ExtentSparkReporter htmlReporter;
    ExtentReports reports;
    ThreadLocal<ExtentTest> test = new ThreadLocal<>();

    public void configureReport() {

        String timestamp = new SimpleDateFormat("yyyy.MM.dd.HH.mm.ss").format(new Date());
        String reportName = "API-Automation-Report-" + timestamp + ".html";

        String path = System.getProperty("user.dir") 
                + File.separator + "Reports"
                + File.separator + reportName;

        htmlReporter = new ExtentSparkReporter(path);
        reports = new ExtentReports();
        reports.attachReporter(htmlReporter);

        // System Info
        reports.setSystemInfo("Project", "PetStore API Automation");
        reports.setSystemInfo("Environment", "QA");
        reports.setSystemInfo("User", "Payal Bhosale");
        reports.setSystemInfo("OS", System.getProperty("os.name"));

        // Report UI Configuration
        htmlReporter.config().setDocumentTitle("API Automation Report");
        htmlReporter.config().setReportName("PetStore API Test Results");
        htmlReporter.config().setTheme(Theme.DARK);
    }

    @Override
    public void onStart(ITestContext context) {
        configureReport();
    }

    @Override
    public void onFinish(ITestContext context) {
        reports.flush();
    }

    @Override
    public void onTestStart(ITestResult result) {
        test.set(reports.createTest(result.getName()));
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        test.get().log(Status.PASS,
                MarkupHelper.createLabel("Test Passed: " + result.getName(), ExtentColor.GREEN));
    }

    @Override
    public void onTestFailure(ITestResult result) {

        test.get().log(Status.FAIL,
                MarkupHelper.createLabel("Test Failed: " + result.getName(), ExtentColor.RED));

        test.get().fail(result.getThrowable());
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        test.get().log(Status.SKIP,
                MarkupHelper.createLabel("Test Skipped: " + result.getName(), ExtentColor.YELLOW));
    }
}