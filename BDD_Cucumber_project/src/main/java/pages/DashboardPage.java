package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class DashboardPage {
    private WebDriver driver;
    public DashboardPage(WebDriver driver)
    {
        this.driver=driver;
    }
    private By dashboardTitle=By.xpath("//h6[normalize-space()='Dashboard']");

    public String getPageTitle()
    {
        return driver.findElement(dashboardTitle).getText();
    }
}
