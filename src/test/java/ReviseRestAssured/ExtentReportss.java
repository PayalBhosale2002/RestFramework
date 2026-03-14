package ReviseRestAssured;

import java.io.File;
import java.awt.Desktop;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.*;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.Markup;
import com.aventstack.extentreports.markuputils.MarkupHelper;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentReportss implements ITestListener {

    ExtentReports reports;
    ExtentSparkReporter spark;
    ExtentTest test;
    String reportPath;

    @Override
    public void onStart(ITestContext context) {
        try {
            // Timestamp for unique report
            String timestamp = new SimpleDateFormat("yyyy.MM.dd.HH.mm.ss").format(new Date());
            reportPath = System.getProperty("user.dir") + "/Reports/TestReport-" + timestamp + ".html";

            // Ensure Reports folder exists
            File reportDir = new File(System.getProperty("user.dir") + "/Reports");
            if (!reportDir.exists()) {
                reportDir.mkdir();
            }

            // Setup ExtentReports
            spark = new ExtentSparkReporter(reportPath);
            reports = new ExtentReports();
            reports.attachReporter(spark);

            System.out.println("Report will generate at: " + reportPath);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public void onTestStart(ITestResult result) {
        test = reports.createTest(result.getName());
    }

    @Override
    public void onTestSuccess(ITestResult result) {
   test.pass(MarkupHelper.createLabel("Passed", ExtentColor.INDIGO));
      
    }

    @Override
    public void onTestFailure(ITestResult result) {
        test.fail("Test Failed");
        test.fail(result.getThrowable()); // logs exception
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        test.skip("Test Skipped");
    }

    @Override
    public void onFinish(ITestContext context) {
        reports.flush();

      
        try {
            if (Desktop.isDesktopSupported()) {
                Desktop.getDesktop().browse(new File(reportPath).toURI());
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}