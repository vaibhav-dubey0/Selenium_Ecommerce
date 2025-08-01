package vaibhav.standered.ReUseCode;

import java.io.File;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

public class GlobalUseful {


    public String getScreenshot(String testName, WebDriver driver) {
    // Save inside target/surefire-reports or test-output folder
    String screenshotDir = System.getProperty("user.dir") + "\\src\\test\\java\\vaibhav\\standered\\Report\\ScreenshotImages\\";
    File dir = new File(screenshotDir);
    if (!dir.exists()) {
        dir.mkdirs();
    }
    String screenshotPath = screenshotDir + testName + ".png";

    TakesScreenshot ts = (TakesScreenshot) driver;
    File source = ts.getScreenshotAs(OutputType.FILE);
    File destination = new File(screenshotPath);
    try {
        FileUtils.copyFile(source, destination);
    } catch (Exception e) {
        e.printStackTrace();
    }

    // Return relative path to embed inside report
    return "Screenshots/" + testName + ".png";
}

}
