package vaibhav.standered;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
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

public class FinalClass {

    WebDriver driver;
    String[] items = { "ZARA COAT 3", "IPHONE 13 PRO" };
    String country = "India";

    ExtentReports extent;

    @BeforeClass
    public void setUp() {
        CreateTestReport report = new CreateTestReport();
        extent = report.createReport();

        ExtentTest setupTest = extent.createTest("Setup & Login Test");
        ExtractGlobalValue config = new ExtractGlobalValue();
        driver = config.getGlobalProperties();

        setupTest.info("Driver initialized and configuration loaded");
    }

    @Test
    public void loginTest() {
        ExtentTest loginTest = extent.createTest("Login Test");
        loginTest.info("Starting login test");

        String email = "pikasho@gmail.com";
        String password = "Vaibhav123";
        String url = "https://rahulshettyacademy.com/client";

        Login login = new Login(driver);
        login.loginUrl(url);
        login.setLoginDetails(email, password);

        loginTest.pass("Login test completed successfully");
    }

    @Test(dependsOnMethods = "loginTest")
    public void addItemsToCart() {
        ExtentTest addCartTest = extent.createTest("Add Items to Cart Test");
        addCartTest.info("Adding items to cart");

        AddElementToKart addElementToKart = new AddElementToKart(driver);
        addElementToKart.addItemToCart(items);
        addElementToKart.openCart();

        addCartTest.pass("Items added to cart successfully");
    }

    @Test(dependsOnMethods = "addItemsToCart")
    public void viewCartAndCheckout() {
        ExtentTest cartTest = extent.createTest("View Cart and Checkout Test");
        cartTest.info("Viewing cart and proceeding to checkout");

        CartDetails cartDetails = new CartDetails(driver);
        cartDetails.viewCartItems(items);
        cartDetails.verifyCartTotal();
        cartDetails.clickCheckout();

        cartTest.pass("Cart viewed and checkout initiated successfully");
    }

    @Test(dependsOnMethods = "viewCartAndCheckout")
    public void enterDeliveryDetailsAndPlaceOrder() {
        ExtentTest deliveryTest = extent.createTest("Enter Delivery Details and Place Order Test");
        deliveryTest.info("Entering delivery details and placing order");

        DeliveryDetail deliveryDetail = new DeliveryDetail(driver);
        deliveryDetail.selectCountry(country);
        deliveryDetail.placeOrder();

        deliveryTest.pass("Order placed successfully");
    }

    @Test(dependsOnMethods = "enterDeliveryDetailsAndPlaceOrder")
    public void verifyOrderConfirmation() {
        ExtentTest confirmTest = extent.createTest("Verify Order Confirmation Test");
        confirmTest.info("Verifying order confirmation");

        OrderConformation orderConformation = new OrderConformation(driver);
        orderConformation.verifyOrderConfirmation();
        orderConformation.downloadInvoice();

        confirmTest.pass("Order confirmation verified");
    }

    @Test(dependsOnMethods = "verifyOrderConfirmation")
    public void verifyWithOrderHistory() {
        ExtentTest historyTest = extent.createTest("Verify Order History Test");
        historyTest.info("Verifying order history and items");

        OrdersCheck orderHistory = new OrdersCheck(driver);
        orderHistory.verifyWithOrderHistory(items);
        orderHistory.verifyOrderItems(items);
        orderHistory.deleteOrder();
        orderHistory.verifyDeleteOrderSuccess();

        historyTest.pass("Order history verified and order deleted");
    }

    @AfterClass
    public void tearDown() {
        try {
            if (driver != null) {
                driver.quit();
            }
            if (extent != null) {
                extent.flush();
            }
            System.out.println("Test completed successfully!");
        } catch (Exception e) {
            System.err.println("Error during teardown: " + e.getMessage());
        }
    }
}
