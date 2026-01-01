package javascriptPackage;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class HandlingDisabledElements
{
    public static void main(String[] args) {

        try
        {
            WebDriver driver = new ChromeDriver();

            driver.manage().window().maximize();

            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

            driver.get("https://www.oracle.com/in/java/technologies/javase-jdk8-doc-downloads.html");

            driver.findElement(By.xpath("//a[@data-lbl='lightbox-open-jdk-8u471-docs-all.zip']"))
                    .click();

            JavascriptExecutor executor = (JavascriptExecutor) driver;

            WebElement downloadButton = driver.findElement(By.xpath("//a[contains(@href,'https://download.oracle.com/otn-pub/java/jdk/8u471-b09/99a6cb9582554a09bd4ac60f73f9b8e6/jdk-8u471-docs-all.zip')]"));

            executor.executeScript("arguments[0].click()  ",downloadButton);
        }
        catch (Exception e)
        {
            e.printStackTrace();
        }

    }
}
