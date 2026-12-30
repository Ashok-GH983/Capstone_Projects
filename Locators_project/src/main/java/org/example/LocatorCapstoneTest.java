package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import java.time.Duration;
import java.util.List;


public class LocatorCapstoneTest {
    public static void main(String args[]) {
        WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("D:/locator-capstone/index.html");

        driver.findElement(By.id("username")).sendKeys("Ashok");
        driver.findElement(By.name("password")).sendKeys("Akula123");
        driver.findElement(By.cssSelector("#loginBtn")).click();

        WebElement heading = driver.findElement(By.tagName("h1"));
        System.out.println(heading.getText());

        driver.findElement(By.linkText("Students")).click();
        driver.findElement(By.partialLinkText("ports")).click();

        System.out.println(driver.findElement(By.xpath("//*[@id=\"studentPanel\"]/h2")).getText());


        WebElement searchTextBox=driver.findElement(By.xpath("//button[text()='Search']"));
        System.out.println(searchTextBox.getText());
        WebElement addStudent=driver.findElement(By.cssSelector("button#addStudentBtn"));
        System.out.println(addStudent.getText());
        WebElement emailBox=driver.findElement(By.cssSelector("input[id='studentEmail'][type='email']"));
        emailBox.sendKeys("ashok@gmail.com");
        WebElement saveStudent=driver.findElement(By.cssSelector("#saveStudentBtn"));
        System.out.println(saveStudent.getText());

        List<WebElement> mainNavLinks=driver.findElements(By.cssSelector("#mainNav a"));
        for(WebElement link:mainNavLinks)
        {
            System.out.println(link.getText());
        }
        driver.findElement(By.cssSelector("input[name='studentName'][type='text']")).sendKeys("Ashok kumar Akula");


        WebElement title=driver.findElement(By.xpath("//h1[@id='portalTitle']"));
        System.out.println(title.getText());
        WebElement search=driver.findElement(By.xpath("//button[normalize-space()='Search']"));
        System.out.println(search.getText());
        driver.findElement(By.xpath("//input[starts-with(@id,'student')]")).sendKeys("HI");
//        driver.findElement(By.xpath("//label[@for='studentEmail']/following-sibling::input")).sendKeys("pavan@gmail.com");

        List<WebElement> tableData=driver.findElements(By.xpath("//table/tbody/tr[1]/td"));
        for(WebElement data:tableData)
        {
            System.out.println(data.getText());
        }
        driver.findElement(By.xpath("//table/tbody/tr/td[5]/button[contains(@class,'editBtn')]"));

        driver.findElement(By.xpath("//input[@id='rollNumber' and @name='rollNumber']")).sendKeys("23761A1202");

        WebElement dropdown=driver.findElement(By.xpath("//select[@id='department']"));
        Select select=new Select(dropdown);
        select.selectByVisibleText("CSE");

        driver.findElement(By.cssSelector("input[type='radio'][value='Male']")).click();
        driver.findElement(By.cssSelector("input[id='terms'][name='terms']")).click();
        driver.findElement(By.xpath("//button[@id='saveStudentBtn']")).click();

        //level-4
        List<WebElement> rows=driver.findElements(By.xpath("//table/tbody/tr"));
        System.out.println(rows.size());

        List<WebElement> links=driver.findElements(By.tagName("a"));
        System.out.println("Total Links: "+links.size());
        for(WebElement link:links)
        {
            System.out.println(link.getText());
        }
        try{
            driver.findElement(By.id("input"));
        }
        catch(NoSuchElementException e)
        {
            System.out.println("Element Not Found");
        }

    }

}