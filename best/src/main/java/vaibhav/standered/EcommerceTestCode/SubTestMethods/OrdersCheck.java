package vaibhav.standered.EcommerceTestCode.SubTestMethods;

import java.util.List;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

import vaibhav.standered.EcommerceTestCode.AbstractGlobal;

public class OrdersCheck extends AbstractGlobal {

    WebDriver driver;

    public OrdersCheck(WebDriver driver) {
        super(driver);
        this.driver = driver;
        PageFactory.initElements(driver, this);

    }

    @FindBy(xpath = "(//li/button)[2]")
    private WebElement orderTab;

    @FindBy(xpath = "//tbody/tr/th")
    private List<WebElement> orderList;

    @FindBy(xpath = "//tbody/tr/td[2]")
    private List<WebElement> orderItems;

    @FindBy(xpath = "//tbody/tr/td/button[contains(@class,'btn-danger')]")
    private List<WebElement> deleteButton;

    public void verifyWithOrderHistory(String[] items) {

      //  

       ((JavascriptExecutor) driver).executeScript(
        "arguments[0].scrollIntoView({block: 'center', inline: 'nearest'});", orderTab);

        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            
            e.printStackTrace();
        } 
        // Wait for the scroll to complete
        waitForElementToBeClickable(orderTab);
        orderTab.click();

        waitForElementToBeVisible(orderList.get(0));
        Assert.assertEquals(orderList.size(), items.length,
                "Mismatch: Added " + orderList.size() + " vs Expected " + items.length);

    }

    public void verifyOrderItems(String[] items) {

        for (String item : items) {
            boolean found = false;
            for (WebElement orderItem : orderItems) {
                waitForElementToBeVisible(orderItem);
                if (orderItem.getText().equals(item)) {
                    System.out.println("Item found in order history: " + item);
                    found = true;
                    break;
                }
            }
            Assert.assertTrue(found, "Item not found in order history: " + item);
        }
    }

    // public void deleteOrder() {

    //     System.out.println("Delete order functionality is not implemented yet.");

    //     for (WebElement deleteBtn : deleteButton) {
    //         waitForElementToBeVisible(deleteBtn);
    //         waitForElementToBeClickable(deleteBtn);
    //         deleteBtn.click();
    //         try {
    //             Thread.sleep(1000);
    //         } catch (InterruptedException e) {
                
    //             e.printStackTrace();
    //         }
    //         System.out.println("Order  deleted successfully.");

    //     }
    // }

    public void deleteOrder() {
    System.out.println("Deleting orders...");

    while (true) {
        try {
            
            if (deleteButton.isEmpty()) {
                break;
            }

            WebElement deleteBtn = deleteButton.get(0); // Delete one at a time
            waitForElementToBeClickable(deleteBtn);
            deleteBtn.click();
            System.out.println(deleteBtn.getText() + " order deleted successfully.");

            // Optional short wait for UI update (can be replaced with explicit wait)
            Thread.sleep(1000);

        } catch (StaleElementReferenceException e) {
            System.out.println("Caught StaleElementReferenceException, retrying...");
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}


    public void verifyDeleteOrderSuccess() {

        System.out.println("Verify delete order success functionality is not implemented yet.");
        // //waitForElementToBeVisible(orderList.get(0));
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            
            e.printStackTrace();
        } // Wait for the deletion to complete
        Assert.assertEquals(orderList.size(), 0);

    }

}
