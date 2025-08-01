package vaibhav.standered;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;

import vaibhav.standered.EcommerceTestCode.GlobalProperty.ExtractGlobalValue;
import vaibhav.standered.EcommerceTestCode.SubTestMethods.AddElementToKart;
import vaibhav.standered.EcommerceTestCode.SubTestMethods.CartDetails;
import vaibhav.standered.EcommerceTestCode.SubTestMethods.DeliveryDetail;
import vaibhav.standered.EcommerceTestCode.SubTestMethods.Login;
import vaibhav.standered.EcommerceTestCode.SubTestMethods.OrderConformation;
import vaibhav.standered.EcommerceTestCode.SubTestMethods.OrdersCheck;
import vaibhav.standered.ExtractReportClass.CreateTestReport;


public class RunWithMultipleUserViaDataProvider {

    WebDriver driver;
    String[] items = { "ZARA COAT 3", "IPHONE 13 PRO" };
    String country = "India";

    ExtentReports extent;
    ExtentTest test;

    @BeforeMethod
    public void setUp() {
        ExtractGlobalValue config = new ExtractGlobalValue();
        driver = config.getGlobalProperties();


        CreateTestReport report = new CreateTestReport();
        extent = report.createReport();

        test = extent.createTest("Setup & Test for Multiple Users via Data Provider");

    }
    @Test(dataProvider = "getLoginData")
    public void completeFlow(String email, String password, String url) {

        test.info("Starting Test with Data Provider");
        test = extent.createTest("Test with Data Provider");
        // Login
        Login login = new Login(driver);
        login.loginUrl(url);
        login.setLoginDetails(email, password);

        // Add items to cart
        AddElementToKart addElementToKart = new AddElementToKart(driver);
        addElementToKart.addItemToCart(items);
        addElementToKart.openCart();

        // View cart items and proceed to checkout
        CartDetails cartDetails = new CartDetails(driver);
        cartDetails.viewCartItems(items);
        cartDetails.verifyCartTotal();
        cartDetails.clickCheckout();

        // Enter delivery details and place order
        DeliveryDetail deliveryDetail = new DeliveryDetail(driver);
        deliveryDetail.selectCountry(country);
        deliveryDetail.placeOrder();

        // Verify order confirmation
        OrderConformation orderConformation = new OrderConformation(driver);
        orderConformation.verifyOrderConfirmation();
        orderConformation.downloadInvoice();

        // Verify order history and items
        OrdersCheck orderHistory = new OrdersCheck(driver);
        orderHistory.verifyWithOrderHistory(items);
        orderHistory.verifyOrderItems(items);
        orderHistory.deleteOrder();
        orderHistory.verifyDeleteOrderSuccess();
    }

    @AfterMethod
    public void tearDown() {
        driver.quit();
        System.out.println("Test completed successfully!");
    }

    @DataProvider
    public Object[][] getLoginData() {
        return new Object[][] {
            { "pikasho@gmail.com", "Vaibhav123", "https://rahulshettyacademy.com/client" },
            { "chacha6666@gmail.com", "Vaibhav@11", "https://rahulshettyacademy.com/client" }
        };
    }
}