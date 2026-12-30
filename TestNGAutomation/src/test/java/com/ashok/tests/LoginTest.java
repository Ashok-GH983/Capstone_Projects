package com.ashok.tests;

import com.ashok.base.BaseTest;
import com.ashok.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {
    @Test(priority = 1, groups = {"smoke"})
    public void validLoginTest() {
        LoginPage page = new LoginPage(getDriver());
        page.login("tomsmith", "SuperSecretPassword!");
        Assert.assertTrue(page.isSecureAreaDisplayed(), "Expected secure area after valid login");
        Assert.assertTrue(page.getFlashMessage().contains("You logged into a secure area!"));
    }

    @Test(priority = 2, groups = {"regression"})
    public void invalidUsernameTest() {
        LoginPage page = new LoginPage(getDriver()); page.login("wronguser", "SuperSecretPassword!");
        Assert.assertTrue(page.getFlashMessage().contains("Your username is invalid!"));
    }

    @Test(priority = 3, groups = {"regression"})
    public void invalidPasswordTest() {
        LoginPage page = new LoginPage(getDriver()); page.login("tomsmith", "wrongpassword");
        Assert.assertTrue(page.getFlashMessage().contains("Your password is invalid!"));
    }

    @Test(priority = 4, groups = {"regression"})
    public void emptyCredentialsTest() {
        LoginPage page = new LoginPage(getDriver()); page.login("", "");
        Assert.assertTrue(page.getFlashMessage().contains("Your username is invalid!"));
    }

    @Test(priority = 5, groups = {"smoke"})
    public void logoutTest() {
        LoginPage page = new LoginPage(getDriver()); page.login("tomsmith", "SuperSecretPassword!");
        Assert.assertTrue(page.isSecureAreaDisplayed()); page.clickLogout();
        Assert.assertTrue(page.isLoginPageDisplayed(), "Login page should appear after logout");
    }

    @Test(enabled = false, description = "Disabled example")
    public void disabledExampleTest() { Assert.fail("This disabled test must not run"); }
}
