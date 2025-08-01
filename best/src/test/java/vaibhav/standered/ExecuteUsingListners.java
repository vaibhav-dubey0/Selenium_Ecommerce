package vaibhav.standered;

import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import vaibhav.standered.EcommerceTestCode.GlobalProperty.ExtractGlobalValue;
import vaibhav.standered.EcommerceTestCode.SubTestMethods.AddElementToKart;
import vaibhav.standered.EcommerceTestCode.SubTestMethods.CartDetails;
import vaibhav.standered.EcommerceTestCode.SubTestMethods.DeliveryDetail;
import vaibhav.standered.EcommerceTestCode.SubTestMethods.Login;
import vaibhav.standered.EcommerceTestCode.SubTestMethods.OrderConformation;
import vaibhav.standered.EcommerceTestCode.SubTestMethods.OrdersCheck;

public class ExecuteUsingListners {


     WebDriver driver;
    String[] items = { "ZARA COAT 3", "IPHONE 13 PRO" };
    String country = "India";

    @BeforeClass
    public void setUp(ITestContext context) {
        ExtractGlobalValue config = new ExtractGlobalValue();
        driver = config.getGlobalProperties();
        context.setAttribute("driver", driver);
    }

    @Test
    public void loginTest() {
        String email = "pikasho@gmail.com";
        String password = "Vaibhav123";
        String url = "https://rahulshettyacademy.com/client";
        Login login = new Login(driver);
        login.loginUrl(url);
        login.setLoginDetails(email, password);
    }

    @Test(dependsOnMethods = "loginTest")
    public void addItemsToCart() {
        AddElementToKart addElementToKart = new AddElementToKart(driver);
        addElementToKart.addItemToCart(items);
        addElementToKart.openCart();
    }

    @Test(dependsOnMethods = "addItemsToCart")
    public void viewCartAndCheckout() {
        CartDetails cartDetails = new CartDetails(driver);
        cartDetails.viewCartItems(items);
        cartDetails.verifyCartTotal();
        cartDetails.clickCheckout();
    }

    @Test(dependsOnMethods = "viewCartAndCheckout")
    public void enterDeliveryDetailsAndPlaceOrder() {
        DeliveryDetail deliveryDetail = new DeliveryDetail(driver);
        deliveryDetail.selectCountry(country);
        deliveryDetail.placeOrder();
    }

    @Test(dependsOnMethods = "enterDeliveryDetailsAndPlaceOrder")
    public void verifyOrderConfirmation() {
        OrderConformation orderConformation = new OrderConformation(driver);
        orderConformation.verifyOrderConfirmation();
        orderConformation.downloadInvoice();
    }

    @Test(dependsOnMethods = "verifyOrderConfirmation")
    public void verifyWithOrderHistory() {
        OrdersCheck orderHistory = new OrdersCheck(driver);
        orderHistory.verifyWithOrderHistory(items);
        orderHistory.verifyOrderItems(items);
        orderHistory.deleteOrder();
        orderHistory.verifyDeleteOrderSuccess();
    }

    @AfterClass
    public void tearDown() {
        driver.quit();
    }
    
}
