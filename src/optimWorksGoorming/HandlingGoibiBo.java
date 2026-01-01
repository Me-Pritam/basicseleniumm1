package optimWorksGoorming;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class HandlingGoibiBo
{
    public static void main(String[] args) {

        try
        {
            ChromeOptions option = new ChromeOptions();

            option.addArguments("--disable-notifications");


            WebDriver driver = new ChromeDriver(option);

            driver.manage().window().maximize();

            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));

            driver.get("https://www.goibibo.com/");


            driver.findElement(By.xpath("//span[@class='logSprite icClose']"))
                    .click();

            driver.findElement(By.xpath("//label[@for='fromCity']"))
                    .click();

            driver.findElement(By.xpath("//input[@aria-controls='react-autowhatever-1']"))
                    .sendKeys("New Delhi");

           List<WebElement>alloptions = driver.findElements(By.xpath("//li[@role='option']/descendant::span[@class='makeFlex flexOne spaceBetween appendRight10']/child::span"));

            selectFromList(alloptions,"New Delhi");

           driver.findElement(By.xpath("//label[@for='toCity']"))
                           .click();


           driver.findElement(By.xpath("//input[@placeholder='To']"))
                   .sendKeys("Hyderabad");

          List<WebElement> allReturnOption = driver.findElements(By.xpath("//li[@role='option']/descendant::span[@class='makeFlex flexOne spaceBetween appendRight10']/child::span"));


          selectFromList(allReturnOption,"Hyderabad");

          driver.findElement(By.xpath("//div[@class='DayPicker-Caption']/following::p[text()='6']"))
                  .click();

          driver.findElement(By.xpath("//div[@data-cy='flightTraveller']"))
                  .click();

          driver.findElement(By.xpath("//li[@data-cy='adults-2']")).click();

          driver.findElement(By.xpath("//li[@data-cy='children-1']")).click();

          driver.findElement(By.xpath("//button[text()='APPLY']")).click();

          driver.findElement(By.xpath("//a[text()='Search']")).click();

            WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(25));

            wait.until(ExpectedConditions.elementToBeClickable( driver.findElement(By.xpath("//span[text()='GOT IT']"))))
                    .click();

          driver.findElement(By.xpath("//p[text()='Departure From New Delhi']/parent::div/descendant::div[@class='appendBottom12 filterTimeSlots ']/descendant::div[contains(text(),'6 am - 12 pm')]"))
                  .click();

          driver.findElement(By.xpath("//p[text()='Airlines']/following::div[@class='checkboxContent']/descendant::p[text()=' Air India   ']/ancestor::label[@class='checkboxContainer ']/child::span"))
                  .click();

            driver.findElement(By.xpath("//p[text()='Airlines']/following::div[@class='checkboxContent']/descendant::p[text()=' IndiGo   ']/ancestor::label[@class='checkboxContainer ']/child::span"))
                    .click();


        }

        catch (Exception e)
        {
            e.printStackTrace();
        }

    }

    public static void  selectFromList(List<WebElement> allOptions,String desiredOption)
    {
        for(WebElement option: allOptions)
        {
            if (option.getText().equals(desiredOption))
            {
                option.click();
                break;
            }
        }
    }


    //
}
