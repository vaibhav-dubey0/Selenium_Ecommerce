package vaibhav.standered.ExtractReportClass;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class CreateTestReport {

    public  ExtentReports createReport() {

        String reportPath=System.getProperty("user.dir") + "\\src\\test\\java\\vaibhav\\standered\\Report\\index.html";

        ExtentSparkReporter spark = new ExtentSparkReporter(reportPath);
        spark.config().setDocumentTitle("Ecommerce Test Report");
        spark.config().setReportName("Ecommerce Test Automation");

        ExtentReports extent = new ExtentReports();
        extent.attachReporter(spark);
        extent.setSystemInfo("Tester", "Vaibhav Dubey");
        extent.setSystemInfo("Environment", "QA");

        return extent;

    }
    
}
