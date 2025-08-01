package vaibhav.standered.EcommerceTestCode.SubTestMethods;

import vaibhav.standered.EcommerceTestCode.AbstractGlobal;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

public class CartDetails extends AbstractGlobal {

    WebDriver driver;
    public CartDetails(WebDriver driver) {
        super(driver); // Call the superclass constructor to initialize the WebDriver
        // Constructor for CartDetails
        // This can be used to initialize any necessary fields or perform setup tasks
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath = "//div[@class='cartSection']/h3")
    List<WebElement> addedItems;

    @FindBy(xpath = "//div[@class=\\\"cartSection\\\"]/h3")
    List<WebElement> addedItemsPList;

    @FindBy(xpath = "//li[@class='totalRow'][span[text()='Total']]/span[@class='value']")
    WebElement totalPriceElement;

    @FindBy(xpath = "//div[contains(@class,'prodTotal')]//p")
    List<WebElement> priceElements;

    @FindBy(xpath = "//button[text()='Checkout']")
    WebElement checkoutButton;

    // Add methods to interact with the cart details page

    public void viewCartItems(String[] items) {

        waitForElementToBeVisible(addedItems.get(0));
        Assert.assertEquals(addedItems.size(), items.length,
                "Mismatch: Added " + addedItems.size() + " vs Expected " + items.length);

        for (String item : items) {

            boolean found = false;
            for (WebElement addedItem : addedItems) {
                // Check if the text of the added item matches the expected item
                // This ensures that the item is present in the cart
                waitForElementToBeVisible(addedItem);
                if (addedItem.getText().equals(item)) {
                    found = true;
                    break;
                }

            }
            Assert.assertTrue(found, "Item not found in cart: " + item);
        }
    }

    public int getTotalPrice() {

        // Get the total price displayed in the cart
        String totalPriceText = totalPriceElement.getText();
        // Extract the numeric value from the text
        return Integer.parseInt(totalPriceText.replaceAll("[^0-9]", ""));
    }

    public int getExpectedTotalPrice() {
        // Calculate the expected total price based on the prices of items in the cart
        int totalPrice = 0;
        for (WebElement priceElement : priceElements) {
            String priceText = priceElement.getText().replaceAll("[^0-9]", "");
            totalPrice += Integer.parseInt(priceText);
        }
        return totalPrice;
    }

    public void verifyCartTotal() {
        // This method verifies that the total price in the cart matches the expected total price
        int totalPrice = getTotalPrice();
        int expectedTotal = getExpectedTotalPrice();

        System.out.println("Calculated total: " + totalPrice);
        System.out.println("Expected total: " + expectedTotal);

        // Assert that the total price matches the expected total
        Assert.assertEquals(totalPrice, expectedTotal, "Cart total mismatch!");

    }

    public void clickCheckout() {
        // This method clicks the checkout button to proceed with the purchase

        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", checkoutButton);

        waitForInvisibilityOfElementLocated(By.cssSelector(".ngx-spinner-overlay"));

        waitForElementToBeClickable(checkoutButton);
        checkoutButton.click();

    }
    
}

