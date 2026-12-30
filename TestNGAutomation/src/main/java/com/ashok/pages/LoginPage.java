package com.ashok.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {
    private final WebDriver driver;
    private final By username = By.id("username");
    private final By password = By.id("password");
    private final By loginButton = By.cssSelector("button[type='submit']");
    private final By flash = By.id("flash");
    private final By logoutButton = By.cssSelector("a.button");

    public LoginPage(WebDriver driver) { this.driver = driver; }
    public void enterUsername(String value) { driver.findElement(username).clear(); driver.findElement(username).sendKeys(value); }
    public void enterPassword(String value) { driver.findElement(password).clear(); driver.findElement(password).sendKeys(value); }
    public void clickLogin() { driver.findElement(loginButton).click(); }
    public void login(String user, String pass) { enterUsername(user); enterPassword(pass); clickLogin(); }
    public String getFlashMessage() { return driver.findElement(flash).getText(); }
    public boolean isSecureAreaDisplayed() { return driver.getCurrentUrl().contains("/secure"); }
    public void clickLogout() { driver.findElement(logoutButton).click(); }
    public boolean isLoginPageDisplayed() { return driver.findElement(username).isDisplayed(); }
}
