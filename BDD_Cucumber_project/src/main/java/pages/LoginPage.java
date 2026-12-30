package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class LoginPage {
    WebDriver driver;
    public LoginPage(WebDriver driver)
    {
        this.driver=driver;
    }
    private By username=By.name("username");
    private By password=By.name("password");
    private By loginButton= By.xpath("//button[@type='submit']");

    public void enterUsername(String user)
    {
        driver.findElement(username).sendKeys(user);
    }
    public void enterPassword(String pass)
    {
        driver.findElement(password).sendKeys(pass);
    }
    public void clickLoginButton()
    {
        driver.findElement(loginButton).click();
    }

}
