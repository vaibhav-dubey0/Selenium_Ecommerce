package vaibhav.standered.EcommerceTestCode.SubTestMethods;
import vaibhav.standered.EcommerceTestCode.AbstractGlobal;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

public class OrderConformation extends AbstractGlobal {

    WebDriver driver;

    public OrderConformation(WebDriver driver) {
        super(driver);
        this.driver = driver;
        PageFactory.initElements(driver, this);
        
    }

    @FindBy(xpath = "//tr/td/h1")
    private WebElement orderConfirmationMessage;

    @FindBy(xpath = "//tr/button[1]")
    private WebElement downloadInvoiceButton;


    public void verifyOrderConfirmation() {

        waitForElementToBeVisible(orderConfirmationMessage);
        String confirmationMessage = orderConfirmationMessage.getText().trim();
        System.out.println("Order Confirmation Message: " + confirmationMessage);

        String actualText = "Thankyou for the order.";
        Assert.assertTrue(actualText.equalsIgnoreCase(confirmationMessage));

    }

    public void downloadInvoice() {
        // Implement the logic to download the invoice if required
        // This could involve clicking a download button or link
        // For now, we will just print a message
        System.out.println("Download invoice functionality is not implemented yet.");
        waitForElementToBeClickable(downloadInvoiceButton);
        downloadInvoiceButton.click();
        System.out.println("Invoice downloaded successfully.");

    }


    

}

