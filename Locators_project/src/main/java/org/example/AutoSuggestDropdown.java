package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;
import java.util.List;

public class AutoSuggestDropdown {
    public static void main(String args[])
    {
        WebDriver driver=new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://google.com");

        driver.findElement(By.xpath("//textarea[@class=\"gLFyf\"]")).sendKeys("Selenium");

        List<WebElement> options=driver.findElements(By.xpath("//div[@role='presentation' and @class=\"OBMEnb\"]/ul/li//div[@role='option']"));

        for(WebElement op:options)
        {
            System.out.println(op.getText());
            if(op.getText().equals("selenium"))
            {
                op.click();
            }
        }
    }
}
