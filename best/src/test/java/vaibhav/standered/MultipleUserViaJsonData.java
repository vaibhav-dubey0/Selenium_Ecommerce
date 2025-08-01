package vaibhav.standered;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;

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
import vaibhav.standered.jsonData.JsonToHashMap;

public class MultipleUserViaJsonData {

    WebDriver driver;
    ExtentReports extent;
    ExtentTest test;

    @BeforeMethod
    public void setUp() {
        ExtractGlobalValue config = new ExtractGlobalValue();
        driver = config.getGlobalProperties();


        CreateTestReport report = new CreateTestReport();
        extent = report.createReport();

        test = extent.createTest("Setup & Login Test");

    }

    @Test(dataProvider = "getLoginData")
    public void completeFlow(HashMap<String, Object> loginData) {
        // Login
        test.info("Starting Tesst in One With Json Input Data");
        test = extent.createTest("Test with JSON Data");
        Login login = new Login(driver);
        login.loginUrl((String) loginData.get("url"));
        login.setLoginDetails((String) loginData.get("email"), (String) loginData.get("password"));

        // Get items and country from JSON
        List<String> itemsList = (List<String>) loginData.get("items");
        String[] items = itemsList.toArray(new String[0]);
        String country = (String) loginData.get("country");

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
    public Object[][] getLoginData() throws IOException {
        String filePath = System.getProperty("user.dir") + "\\src\\test\\java\\vaibhav\\standered\\jsonData\\DataPackage.json";
        List<HashMap<String, Object>> data = JsonToHashMap.convertJsonToListOfHashMap(filePath);

        Object[][] result = new Object[data.size()][1];
        for (int i = 0; i < data.size(); i++) {
            result[i][0] = data.get(i);
        }
        return result;
    }
}