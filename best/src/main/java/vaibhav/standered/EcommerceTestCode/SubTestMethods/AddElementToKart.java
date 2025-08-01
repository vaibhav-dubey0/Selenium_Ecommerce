package vaibhav.standered.EcommerceTestCode.SubTestMethods;

import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import vaibhav.standered.EcommerceTestCode.AbstractGlobal;

public class AddElementToKart extends AbstractGlobal {

    private WebDriver driver;

    public AddElementToKart(WebDriver driver) {

        super(driver);
        this.driver = driver;
        PageFactory.initElements(driver, this);

    }

    @FindBy(css = ".mb-3")
    private List<WebElement> itemList;

    @FindBy(xpath = "//button/i[contains(@class, 'fa-shopping-cart')]")
    private WebElement cartIcon;
    

   public void addItemToCart(String itemName[]) {

        for (WebElement itemCard : itemList) {
            String currentItemName = itemCard.findElement(By.xpath(".//div[@class='card-body']/h5/b")).getText();

            for (String item : itemName) {
                if (currentItemName.equals(item)) {

                    WebElement addButton = itemCard.findElement(By.xpath(".//div[@class='card-body']/button[2]"));
                    waitForElementToBeClickable(addButton);
                    addButton.click();
                    break;
                    
                } 
            }

            try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                } 
        }
    }

    public void openCart() {

        // Wait for the cart icon to be clickable and then click it
        try{
        Thread.sleep(1000); // Optional wait to ensure the page is loaded
        waitForElementToBeClickable(cartIcon);
        cartIcon.click(); 
        } catch (Exception e) {
            System.out.println("Cart icon not found or not clickable: " + e.getMessage());
        }

   }

}

