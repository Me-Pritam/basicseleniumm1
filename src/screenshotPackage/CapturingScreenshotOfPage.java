package screenshotPackage;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

import java.io.File;

public class CapturingScreenshotOfPage
{
    public static void main(String[] args) {
        try
        {
            WebDriver driver = new ChromeDriver();

            driver.manage().window().maximize();

            driver.get("https://www.flipkart.com/");

            TakesScreenshot screenshot = (TakesScreenshot) driver;

            File tempFile = screenshot.getScreenshotAs(OutputType.FILE);

            File srcFile = new File("./ScreenshotFolder/DemoSS.png");

            FileHandler.copy(tempFile,srcFile);

        }
        catch (Exception e)
        {
            e.printStackTrace();
        }
    }
}
