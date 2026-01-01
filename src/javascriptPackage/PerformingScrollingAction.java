package javascriptPackage;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class PerformingScrollingAction
{
    public static void main(String[] args) {

        try
        {
            WebDriver driver = new ChromeDriver();

            driver.manage().window().maximize();

            driver.get("https://www.flipkart.com/");

            driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(30));

            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));

            WebElement renderBox = driver.findElement(By.cssSelector("div[id='container']"));

            JavascriptExecutor executor = (JavascriptExecutor) driver;

            Thread.sleep(3000);

            executor.executeScript("arguments[0].scrollTo(0,2000)",renderBox);

        }
        catch (Exception e)
        {
            e.printStackTrace();
        }

    }
}
