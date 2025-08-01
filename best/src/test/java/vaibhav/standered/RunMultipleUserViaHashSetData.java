package vaibhav.standered;

import java.util.HashMap;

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


public class RunMultipleUserViaHashSetData {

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

        test = extent.createTest("Setup Ecommerce Test for Multiple Users via HashMap Data");

    }

    @Test(dataProvider = "getLoginData")
    public void completeFlow(HashMap<String, String> loginData) {

        test.info("Starting Test with HashMap Data");
        test = extent.createTest("Test with HashMap Data");
        // Login
        Login login = new Login(driver);
        login.loginUrl(loginData.get("url"));
        login.setLoginDetails(loginData.get("email"), loginData.get("password"));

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

        HashMap<String, String> map = new HashMap<>();
        map.put("email", "pikasho@gmail.com");
        map.put("password", "Vaibhav123");
        map.put("url", "https://rahulshettyacademy.com/client");

        HashMap<String, String> map1 = new HashMap<>();
        map1.put("email", "chacha6666@gmail.com");
        map1.put("password", "Vaibhav@11");
        map1.put("url", "https://rahulshettyacademy.com/client");

        return new Object[][] {
            { map },
            { map1 }
        };
    }
    
}
