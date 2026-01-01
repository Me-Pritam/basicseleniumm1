package drop_down_package;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

import java.time.Duration;

public class FaceBookDOBDropDown
{
    public static void main(String[] args) {

        try
        {
            WebDriver driver = new ChromeDriver();

            driver.manage().window().maximize();

            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

            driver.get("https://www.facebook.com/");

            Actions action = new Actions(driver);

            action.click(driver.findElement(By.xpath("//a[starts-with(@id,'u_0_0_')]")))
                    .perform();

            Select selectDay = new Select(driver.findElement(By.xpath("//select[@aria-label='Day']")));

            selectDay.selectByIndex(24);

            Select selectMonth = new Select(driver.findElement(By.xpath("//select[@aria-label='Month']")));

            selectMonth.selectByValue("12");

            Select selectYear = new Select(driver.findElement(By.xpath("//select[@aria-label='Year']")));

            selectYear.selectByVisibleText("1990  ");




        }
        catch (Exception e)
        {
            e.printStackTrace();
        }
    }
}
