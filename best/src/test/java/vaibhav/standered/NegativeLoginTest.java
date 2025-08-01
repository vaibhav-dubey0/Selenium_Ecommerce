package vaibhav.standered;


import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;

import vaibhav.standered.EcommerceTestCode.GlobalProperty.ExtractGlobalValue;
import vaibhav.standered.EcommerceTestCode.SubTestMethods.Login;
import vaibhav.standered.ExtractReportClass.CreateTestReport;

public class NegativeLoginTest {

    WebDriver driver ;

   ExtentReports extent;
    ExtentTest test;

    @BeforeClass
    public void setUp() {
        ExtractGlobalValue config = new ExtractGlobalValue();
        driver = config.getGlobalProperties();


        CreateTestReport report = new CreateTestReport();
        extent = report.createReport();

        test = extent.createTest("Setup & Login Test");

    }

    @Test
    public void testNegativeLogin() {

        test.info("Starting Negative Login Test");
        test = extent.createTest("Negative Login Test Data");
        // Navigate to the login page
        Login login = new Login(driver);
        login.loginUrl("https://rahulshettyacademy.com/client");
        
        // Attempt to log in with invalid credentials
        login.setLoginDetails("invalid@example.com", "wrongpassword");

        // Verify that the error message is displayed
        String errorMessage = login.getErrMessage();
        System.out.println("Error Message: " + errorMessage);


        Assert.assertTrue(errorMessage.contains("Incorrect email or password"), "Error message is not as expected");
    }

    @AfterClass
    public void tearDown() {
        if (driver != null) {
            driver.quit(); // Close the browser after the test
        }
    }


    
}
