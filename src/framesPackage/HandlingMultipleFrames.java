package framesPackage;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class HandlingMultipleFrames
{
    public static void main(String[] args) {
        try
        {
            WebDriver driver = new ChromeDriver();

            driver.manage().window().maximize();

            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

            driver.get("https://ui.vision/demo/webtest/frames/");

            driver.switchTo().frame(driver.findElement(By.xpath("//frame[@src='frame_1.html']")));

            driver.findElement(By.xpath("//input[@name='mytext1']"))
                    .sendKeys("DemoText1");


            driver.switchTo().defaultContent();


            driver.switchTo().frame(driver.findElement(By.xpath("//frame[@src='frame_2.html']")));

            driver.findElement(By.xpath("//input[@name='mytext2']"))
                    .sendKeys("Demotext2");

            driver.switchTo().defaultContent();

            driver.switchTo().frame(driver.findElement(By.xpath("//frame[@src='frame_3.html']")));

            driver.findElement(By.xpath("//input[@name='mytext3']"))
                    .sendKeys("DemoText3");

            driver.switchTo().frame(driver.findElement(By.xpath("//iframe[contains(@src,'https://docs.google.com/forms/d/1yfUq-GO9BEssafd6TvHhf0D6QLDVG3q5InwNE2FFFFQ/viewform?embedded=true')]")));

            driver.findElement(By.xpath("//div[@id='i9']"))
                    .click();
        }
        catch (Exception e)
        {
            e.printStackTrace();
        }
    }
}
