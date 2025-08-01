package vaibhav.standered;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import vaibhav.standered.EcommerceTestCode.SubTestMethods.Login;

public class Project {

    public static void main(String[] args) {

        String[] items = { "ZARA COAT 3", "IPHONE 13 PRO" };
        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        driver.manage().window().maximize();

        Login login = new Login(driver);

        // Navigate to the login page
        login.loginUrl("https://rahulshettyacademy.com/client");

        // driver.findElement(By.id("userEmail")).sendKeys("pikasho@gmail.com");
        // driver.findElement(By.id("userPassword")).sendKeys("Vaibhav123");
        // driver.findElement(By.id("login")).click();

        
        login.setLoginDetails("pikasho@gmail.com", "Vaibhav123");


        List<WebElement> itemList = driver.findElements(By.cssSelector(".mb-3"));

        for (WebElement itemCard : itemList) {
            String itemName = itemCard.findElement(By.xpath("//div[@class='card-body']/h5/b")).getText();

            for (String item : items) {
                if (itemName.equals(item)) {

                    WebElement addButton = itemCard.findElement(By.xpath(".//div[@class='card-body']/button[2]"));
                    wait.until(ExpectedConditions.elementToBeClickable(addButton));
                    addButton.click();

                    // wait for spinner to disappear
                    // wait.until(ExpectedConditions.invisibilityOfElementLocated(By.cssSelector(".ngx-spinner-overlay")));
                    break;
                }
            }
            try {

                Thread.sleep(1000);

            } catch (InterruptedException e) {

                e.printStackTrace();
            }
        }

        // Click on cart icon after adding
        wait.until(
                ExpectedConditions.elementToBeClickable(By.xpath("//button/i[contains(@class, 'fa-shopping-cart')]")));
        driver.findElement(By.xpath("//button/i[contains(@class, 'fa-shopping-cart')]")).click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@class='cartSection']/h3")));
        List<WebElement> addedItems = driver.findElements(By.xpath("//div[@class='cartSection']/h3"));

        Assert.assertEquals(addedItems.size(), items.length,
                "Mismatch: Added " + addedItems.size() + " vs Expected " + items.length);

        List<WebElement> addedItemsPList = driver.findElements(By.xpath("//div[@class=\"cartSection\"]/h3"));

        for (WebElement element : addedItemsPList) {
            String itemName = element.getText();
            boolean found = false;
            for (String expected : items) {
                if (itemName.equals(expected)) {
                    found = true;
                    break;
                }
            }
            Assert.assertTrue(found, "Unexpected item found in cart: " + itemName);
        }

        List<WebElement> costList = driver.findElements(By.xpath("//div[contains(@class,'prodTotal')]//p"));
        int totalPrice = 0;

        for (WebElement priceElement : costList) {
            String priceText = priceElement.getText().replaceAll("[^0-9]", "");
            totalPrice += Integer.parseInt(priceText);
        }

        String displayedPriceText = driver
                .findElement(By.xpath("//li[@class='totalRow'][span[text()='Total']]/span[@class='value']")).getText()
                .replaceAll("[^0-9]", "");
        int displayedPrice = Integer.parseInt(displayedPriceText);

        System.out.println("Calculated total: " + totalPrice);
        System.out.println("Displayed total: " + displayedPrice);
        Assert.assertEquals(totalPrice, displayedPrice, "Cart total mismatch!");

        // Get the Checkout button
        WebElement checkoutBtn = driver.findElement(By.xpath("//button[text()='Checkout']"));

        // Scroll to the button
        ((org.openqa.selenium.JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);",
                checkoutBtn);

        // Wait for any overlay/spinner to disappear
        wait.until(ExpectedConditions.invisibilityOfElementLocated(By.cssSelector(".ngx-spinner-overlay")));

        // Wait until the checkout button is clickable
        wait.until(ExpectedConditions.elementToBeClickable(checkoutBtn));

        // Finally click it
        checkoutBtn.click();

        // wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@class='field']")));

        // WebElement elementMonth = driver.findElement(By.xpath("//div[@class=\"field
        // small\"]/select[1]"));
        // new Select(elementMonth).selectByValue("12");

        // WebElement elementDay = driver.findElement(By.xpath("//div[@class=\"field
        // small\"]/select[2]"));
        // new Select(elementDay).selectByValue("17");

        // WebElement cvv = driver.findElement(By.xpath("(//div[@class=\"field
        // small\"]/input)[1]"));
        // cvv.sendKeys("123");

        WebElement country = driver.findElement(By.xpath("//input[@placeholder=\"Select Country\"]"));
        country.sendKeys("Indi");

        // Wait for and select the country from dropdown
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[text()=' India']")));
        driver.findElement(By.xpath("//span[text()=' India']")).click();

          try {
            wait.until(ExpectedConditions.invisibilityOfElementLocated(By.cssSelector(".ngx-spinner-overlay")));
        } catch (Exception e) {
            System.out.println("No spinner found or already hidden.");
        }

        // 2. Wait for the "Place Order" button to be present in the DOM
        WebElement placeOrder = wait.until(
            ExpectedConditions.presenceOfElementLocated(By.xpath("//div[@class='actions']/a"))
        );

        // 3. Scroll into view
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", placeOrder);

        // 4. Wait until it is clickable
        wait.until(ExpectedConditions.elementToBeClickable(placeOrder));

        // 5. Try clicking it, fallback to JavaScript click if needed
        try {
            placeOrder.click();
        } catch (ElementClickInterceptedException e) {
            System.out.println("Normal click failed. Retrying with JavaScript click...");
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", placeOrder);
        }
    

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//tr/td/h1")));
        String thankText = driver.findElement(By.xpath("//tr/td/h1")).getText().trim();
        String actualText = "Thankyou for the order.";
        Assert.assertTrue(actualText.equalsIgnoreCase(thankText));

         driver.findElement(By.xpath("//tr/button[1]")).click();
         
        driver.findElement(By.xpath("(//li/button)[2]")).click();

    wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//tbody/tr/th")));
         List<WebElement> expectedOrder = driver.findElements(By.xpath("//tbody/tr/th"));
        int actualOrder = items.length;
        Assert.assertEquals(expectedOrder.size(), actualOrder, "Mismatch in number of items in order history.");

        driver.close();
    }

}
