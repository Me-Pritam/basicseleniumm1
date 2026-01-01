package drop_down_package;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import java.time.Duration;
import java.util.List;

public class HandlingMultiSelectDropDown
{
    public static void main(String[] args) {
        try
        {
            WebDriver driver = new ChromeDriver();

            driver.manage().window().maximize();

            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

            driver.get("https://techcanvass.com/Examples/multi-select.html?srsltid=AfmBOooaBXCaMvxEAnM_JUEBX1K8_qS78K49Q5v6rVSFPHYVBjCmH85v");

            Select multiSelect = new Select(driver.findElement(By.xpath("//select[@id='multiselect']")));

            if (multiSelect.isMultiple())
            {
//                multiSelect.selectByVisibleText("Volvo");
//
//                multiSelect.selectByVisibleText("Audi");

                List<WebElement>allOptions = multiSelect.getOptions();

//                for (WebElement option : allOptions)
//                {
//                    if (option.getText().equals("Volvo") || option.getText().equals("Audi"))
//                    {
//                        option.click();
//                    }
//                }

                for(int i=0; i<allOptions.size(); i++)
                {
                    if (true)
                    {
                        allOptions.get(i).click();
                    }
                }

                for(WebElement option : multiSelect.getAllSelectedOptions())
                {
                    System.out.println(option.getText());
                }

                System.out.println("The First Selected Option ~ "+multiSelect.getFirstSelectedOption().getText());


                Thread.sleep(1000);

//                multiSelect.deselectByVisibleText("Honda");
//
//                multiSelect.deselectByIndex(2);

                    multiSelect.deselectAll();
            }

        }
        catch (Exception e)
        {
            e.printStackTrace();

        }
    }
}
