package tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;
import pages.LoginPage;

public class loginTest {
    @Test
    public void validLoginTest() throws InterruptedException {
        WebDriver driver=new ChromeDriver();
        try{
            driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
            driver.manage().window().maximize();
            LoginPage loginPage=new LoginPage(driver);
            loginPage.login("Admin","admin123");
        }
        finally{
            Thread.sleep(5000);
            driver.quit();
        }
    }
}
