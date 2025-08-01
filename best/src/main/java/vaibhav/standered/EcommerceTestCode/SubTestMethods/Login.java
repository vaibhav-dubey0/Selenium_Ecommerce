package vaibhav.standered.EcommerceTestCode.SubTestMethods;
import vaibhav.standered.EcommerceTestCode.AbstractGlobal;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Login extends AbstractGlobal {

    WebDriver driver;
    public Login(WebDriver driver) {
        super(driver); // Explicitly call the superclass constructor
        // Constructor to initialize the WebDriver instance
        // This allows us to use the WebDriver instance in our methods
        this.driver = driver;
        // Initialize the PageFactory elements
        // This allows us to use the @FindBy annotations to locate elements on the page
        PageFactory.initElements(driver, this);

    }

    @FindBy(id = "userEmail")
    private WebElement userEmail;

    @FindBy(id = "userPassword")
    private WebElement userPassword;

    @FindBy(id = "login")
    private WebElement loginButton;

    @FindBy(id = "toast-container")
    private WebElement toastContainer;

    public void loginUrl(String url) {

        // This method is used to navigate to the login URL
        // It allows us to change the URL if needed without modifying the rest of the code
        driver.get(url);

    }


    //This is my Action Method
    public void setLoginDetails(String email, String password) {
        userEmail.sendKeys(email);
        userPassword.sendKeys(password);
        waitForElementToBeClickable(loginButton);
        loginButton.click();

    }

    public String getErrMessage(){

        waitForElementToBeVisible(toastContainer);
        return toastContainer.getText();
    }

}

