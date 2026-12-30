package com.smartshopper.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
    private WebDriver driver;

    public LoginPage(WebDriver driver)
    {
        this.driver=driver;
        PageFactory.initElements(driver,this);
    }
    @FindBy(id="user-name")
    private WebElement txtUsername;

    @FindBy(id="password")
    private WebElement txtPassword;

    @FindBy(id = "login-button")
    private WebElement btnLogin;

    @FindBy(css = "[data-test='error']")
    private WebElement lblErrorMessage;

    @FindBy(css = "[data-test='error-button']")
    private WebElement btnErrorClose;

    public void enterUsername(String  username)
    {
        txtUsername.clear();
        txtUsername.sendKeys(username);
    }

    public void enterPassword(String password)
    {
        txtPassword.clear();
        txtPassword.sendKeys(password);
    }

    public void clickLogin() {

        btnLogin.click();
    }

    public String getErrorMessage() {

        return lblErrorMessage.getText();
    }

    public void closeErrorMessage() {

        btnErrorClose.click();
    }

    public void login(String username, String password) {

        enterUsername(username);

        enterPassword(password);

        clickLogin();
    }
}
