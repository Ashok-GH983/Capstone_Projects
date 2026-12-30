package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import java.time.Duration;

public class LoginPage {
    WebDriver driver;

    private By usernameField=By.xpath("//input[@name='username']");
    private By passwordField=By.xpath("//input[@name='password']");
    private By loginField=By.xpath("//button[@type='submit']");

    public LoginPage(WebDriver driver)
    {
        this.driver=driver;
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

    }
    public void login(String username,String password)
    {
        driver.findElement(usernameField).sendKeys(username);
        driver.findElement(passwordField).sendKeys(password);
        driver.findElement(loginField).click();
    }
}
