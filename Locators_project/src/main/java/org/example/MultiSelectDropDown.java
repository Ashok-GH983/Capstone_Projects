package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class MultiSelectDropDown {
    public static void main(String args[])
    {
        WebDriver driver=new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://demoqa.com/select-menu");
        driver.manage().window().maximize();

        driver.findElement(By.xpath("//div[@class=\"css-19bb58m\"]/input[@id=\"react-select-4-input\"]")).click();
        List<WebElement> options=driver.findElements(By.xpath("//div[@role=\"listbox\"]/div"));

        for(WebElement op:options)
        {
            String value=op.getText();
            if(value.equals("Green")||value.equals("Red")) {
                op.click();
            }
        }
        driver.findElement(By.xpath("//div[@aria-label=\"Remove Red\"]")).click();
    }
}
