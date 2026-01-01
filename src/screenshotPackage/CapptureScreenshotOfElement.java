package screenshotPackage;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

import java.io.File;
import java.time.Duration;

public class CapptureScreenshotOfElement
{
    public static void main(String[] args) {

        try
        {
            WebDriver driver = new ChromeDriver();

            driver.manage().window().maximize();

            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

            driver.get("https://www.flipkart.com/");

            WebElement flipkartLogo = driver.findElement(By.xpath("//img[@title='Flipkart']"));

            File tempFile= flipkartLogo.getScreenshotAs(OutputType.FILE);

            File srcFile = new File("./ScreenshotFolder/ElementSS.png");

            FileHandler.copy(tempFile,srcFile);
        }
        catch (Exception e)
        {
            e.printStackTrace();
        }

    }
}
