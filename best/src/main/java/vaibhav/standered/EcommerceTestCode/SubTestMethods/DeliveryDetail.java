package vaibhav.standered.EcommerceTestCode.SubTestMethods;

import vaibhav.standered.EcommerceTestCode.AbstractGlobal;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class DeliveryDetail extends AbstractGlobal {

    WebDriver driver;

    public DeliveryDetail(WebDriver driver) {
        super(driver);
        // Constructor to initialize the WebDriver instance
        // This allows us to use the WebDriver instance in our methods
        this.driver = driver;
        // Initialize the PageFactory elements
        // This allows us to use the @FindBy annotations to locate elements on the page
        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath = "//input[@placeholder=\"Select Country\"]")
    WebElement countryDetail;

    @FindBy(xpath = "//span/i[contains(@class,'fa-search')]")
    WebElement countryName;

    @FindBy(xpath = "//div[@class='actions']/a")
    WebElement placeOrderButton;

    public void selectCountry(String country) {

        waitForElementToBeClickable(countryDetail);
        countryDetail.click();
        countryDetail.sendKeys(country);

        waitForElementToBeClickable(countryName);
        countryName.click();


    }

    public void placeOrder() {

        waitForElementToBeClickable(placeOrderButton);

        // Scroll to the place order button to ensure it is in view
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", placeOrderButton);
        waitForElementToBeClickable(placeOrderButton);

        try {

            placeOrderButton.click();
        } 
        
        catch (ElementClickInterceptedException e) {
            System.out.println("Normal click failed. Retrying with JavaScript click...");
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", placeOrderButton);
        } 
        catch (Exception e) {

            System.out.println("Error clicking place order button: " + e.getMessage());
            e.printStackTrace();

        }
        

    }

}

