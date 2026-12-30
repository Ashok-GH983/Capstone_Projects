package stepdefinitions;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

import io.cucumber.java.After;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;

import pages.LoginPage;
import pages.DashboardPage;

public class LoginSteps {

    WebDriver driver;

    LoginPage loginPage;

    DashboardPage dashboardPage;

    @Given("the user is on the login page")
    public void openLoginPage() {

        driver = new ChromeDriver();

        driver.manage().window().maximize();

        driver.manage().timeouts()
                .implicitlyWait(Duration.ofSeconds(10));

        driver.get(
                "https://opensource-demo.orangehrmlive.com/web/index.php/auth/login"
        );

        loginPage = new LoginPage(driver);
    }

    @When("the user enters username {string} and password {string}")
    public void enterCredentials(String username,
                                 String password) {

        loginPage.enterUsername(username);

        loginPage.enterPassword(password);
    }

    @And("the user clicks the login button")
    public void clickLoginButton() {

        loginPage.clickLoginButton();
    }

    @Then("the dashboard should be displayed")
    public void verifyDashboard() {

        dashboardPage = new DashboardPage(driver);

        Assert.assertEquals(
                dashboardPage.getPageTitle(),
                "Dashboard"
        );

        System.out.println("Login Successful");
    }

    @After
    public void tearDown() {

        if (driver != null) {

            driver.quit();
        }
    }
}