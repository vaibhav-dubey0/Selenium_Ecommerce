package vaibhav.standered.TestNGListinerClass;

import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;

import vaibhav.standered.ExtractReportClass.CreateTestReport;
import vaibhav.standered.ReUseCode.GlobalUseful;

public class Listeners implements ITestListener {

    CreateTestReport report = new CreateTestReport();
    ExtentReports extent = report.createReport();
    ThreadLocal<ExtentTest> test = new ThreadLocal<>();
    GlobalUseful globalUseful = new GlobalUseful();

    @Override
    public void onTestStart(ITestResult result) {
        ExtentTest extentTest = extent.createTest(result.getMethod().getMethodName());
        test.set(extentTest);
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        test.get().pass("Test passed: " + result.getMethod().getMethodName());
    }

    @Override
    public void onTestFailure(ITestResult result) {
      //  test.get().fail("Test failed: " + result.getMethod().getMethodName() + " - " + result.getThrowable());

        test.get().fail("Test failed: " + result.getMethod().getMethodName());
        // Capture screenshot
        test.get().fail(result.getThrowable());

        WebDriver driver = (WebDriver) result.getTestContext().getAttribute("driver");
        String screenshotPath = globalUseful.getScreenshot(result.getMethod().getMethodName(), driver);
        try {

        test.get().addScreenCaptureFromPath(screenshotPath, result.getMethod().getMethodName());

        } 
        catch (Exception e) {

        e.printStackTrace();
        }
        
       
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        test.get().skip("Test skipped: " + result.getMethod().getMethodName());
    }

    @Override
    public void onFinish(ITestContext context) {
        extent.flush();
        System.out.println("All tests completed.");
    }
}
