package framesPackage;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import java.time.Duration;

public class HandlingSingleFrame
{
    public static void main(String[] args) {

        try
        {

            WebDriver driver = new ChromeDriver();

            driver.manage().window().maximize();

            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));

            driver.get("https://anniebesant.org/");

            Actions action = new Actions(driver);

            action.scrollToElement(driver.findElement(By.xpath("//div[@class='col-md-12 copyright-item']")))
                    .perform();

            driver.switchTo().frame(driver.findElement(By.xpath("//iframe[@referrerpolicy='no-referrer-when-downgrade']")));

            Thread.sleep(2000);

            action.click(driver.findElement(By.xpath("//button[@aria-label='Show street map']")))
                    .perform();

            Thread.sleep(2000);

            driver.switchTo().defaultContent();


        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
