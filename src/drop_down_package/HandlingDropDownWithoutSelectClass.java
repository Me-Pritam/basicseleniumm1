package drop_down_package;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import java.time.Duration;
import java.util.List;

public class HandlingDropDownWithoutSelectClass
{
    public static void main(String[] args) {

        try
        {
            WebDriver driver = new ChromeDriver();

            driver.manage().window().maximize();

            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));

            driver.get("https://www.jqueryscript.net/demo/Drop-Down-Combo-Tree/");

            Actions action = new Actions(driver);

            driver.findElement(By.xpath("//input[@id='justAnInputBox1']"))
                    .click();

            List<WebElement> allDdOptions= driver.findElements(By.xpath("//input[@id='justAnInputBox1']/following::div[@class='comboTreeDropDownContainer' and @style='display: block;']/descendant::li"));

            for(WebElement option : allDdOptions)
            {
                Thread.sleep(1000);

                if (option.getText().equals("choice 2 2"))
                {
                    option.click();
                    break;
                }
            }


        } catch (Exception e) {
            e.printStackTrace();
        }

    }
}
