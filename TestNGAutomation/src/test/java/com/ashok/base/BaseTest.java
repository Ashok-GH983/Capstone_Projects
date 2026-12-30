package com.ashok.base;


import org.junit.runners.Parameterized;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.*;
import java.time.Duration;

public class BaseTest {
    private static final ThreadLocal<WebDriver> DRIVER = new ThreadLocal<>();

    @BeforeClass(alwaysRun = true)
    public void beforeClass() {
        System.out.println("BeforeClass: " + getClass().getSimpleName());
    }

    @Parameterized.Parameters(name = "browser")
    @BeforeMethod(alwaysRun = true)
    public void setUp(@Optional("chrome") String browser) {
        if (!browser.equalsIgnoreCase("chrome")) throw new IllegalArgumentException("Only Chrome is configured in this demo");
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--start-maximized", "--disable-notifications");
        // For headless execution, add: options.addArguments("--headless=new");
        WebDriver driver = new ChromeDriver(options); // Selenium Manager resolves a compatible driver.
        DRIVER.set(driver);
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(30));
        driver.get("https://the-internet.herokuapp.com/login");
        System.out.println("Browser opened by " + Thread.currentThread().getName());
    }

    protected WebDriver getDriver() { return DRIVER.get(); }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        WebDriver driver = DRIVER.get();
        if (driver != null) { driver.quit(); DRIVER.remove(); }
        System.out.println("Browser closed by " + Thread.currentThread().getName());
    }

    @AfterClass(alwaysRun = true)
    public void afterClass() { System.out.println("AfterClass: " + getClass().getSimpleName()); }
}
