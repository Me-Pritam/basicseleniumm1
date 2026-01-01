package robot_package;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.awt.*;
import java.time.Duration;

public class UsingMouseWheelMethod
{
    public static void main(String[] args) {

        try
        {
            WebDriver driver = new ChromeDriver();

            driver.manage().window().maximize();

            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));

            driver.get("https://pmkisan.gov.in/homenew.aspx?aspxerrorpath=/BeneficiaryStatus_New.aspx");

//            WebElement popUp = driver.findElement(By.xpath("//div[@id='closeBtn-locale-banner-popup']"));
//
//            if (popUp.isDisplayed())
//            {
//               popUp.click();
//            }

                Thread.sleep(10000);

                Robot robot = new Robot();

                robot.mouseWheel(100);

        } catch (Exception e) {
            e.printStackTrace();
        }

    }
}
