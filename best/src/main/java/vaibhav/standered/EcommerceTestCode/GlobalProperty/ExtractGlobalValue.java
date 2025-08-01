package vaibhav.standered.EcommerceTestCode.GlobalProperty;

import java.io.FileInputStream;
import java.time.Duration;
import java.util.Properties;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
public class ExtractGlobalValue {

public WebDriver getGlobalProperties() {
    Properties properties = new Properties();
    WebDriver driver = null;

    try {
        FileInputStream inputStream = new FileInputStream(System.getProperty("user.dir")
                + "\\src\\main\\java\\vaibhav\\standered\\EcommerceTestCode\\GlobalProperty\\GlobelVariabels.properties");
        properties.load(inputStream);
    } catch (Exception e) {
        e.printStackTrace();
    }

    String implicitWait = properties.getProperty("implicitWait");
    String windowMaximize = properties.getProperty("windowMaximize");

    String browserName = null;
    if (System.getProperty("browser") != null) {
        browserName = System.getProperty("browser");
    } else {
        browserName = properties.getProperty("browser");
    }

    String headlessProp = null;
    if (System.getProperty("headless") != null) {
        headlessProp = System.getProperty("headless");
    } else {
        headlessProp = properties.getProperty("headlessMode");  // from your properties file
    }
    boolean isHeadless = "true".equalsIgnoreCase(headlessProp);

    if (browserName.equalsIgnoreCase("chrome")) {
        ChromeOptions chromeOptions = new ChromeOptions();
        if (isHeadless) {
            chromeOptions.addArguments("--headless=new");
            chromeOptions.addArguments("--window-size=1920,1080");
            chromeOptions.addArguments("--disable-gpu");
            chromeOptions.addArguments("--no-sandbox");
            chromeOptions.addArguments("--disable-dev-shm-usage");
        }
        driver = new ChromeDriver(chromeOptions);

    } else if (browserName.equalsIgnoreCase("firefox")) {
        FirefoxOptions firefoxOptions = new FirefoxOptions();
        if (isHeadless) {
            firefoxOptions.addArguments("-headless");
            firefoxOptions.addArguments("--width=1920");
            firefoxOptions.addArguments("--height=1080");
        }
        driver = new FirefoxDriver(firefoxOptions);

    } else if (browserName.equalsIgnoreCase("edge")) {
        EdgeOptions edgeOptions = new EdgeOptions();
    if (isHeadless) {
        edgeOptions.addArguments("--headless"); // safer than --headless=new for Edge
        edgeOptions.addArguments("--disable-gpu");
        edgeOptions.addArguments("--no-sandbox");
        edgeOptions.addArguments("--disable-dev-shm-usage");
        edgeOptions.addArguments("--window-size=1920,1080");
    }
    driver = new EdgeDriver(edgeOptions);

    } else {
        System.out.println("Browser not supported: " + browserName);
        return null;
    }

    if (driver != null) {
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(Long.parseLong(implicitWait)));
        if ("true".equalsIgnoreCase(windowMaximize) && !isHeadless) {
            driver.manage().window().maximize();
        }
    }

    return driver;
}


}
