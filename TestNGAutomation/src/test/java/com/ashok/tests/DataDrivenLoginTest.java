package com.ashok.tests;

import com.ashok.base.BaseTest;
import com.ashok.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class DataDrivenLoginTest extends BaseTest {
    @DataProvider(name = "loginData", parallel = true)
    public Object[][] loginData() {
        return new Object[][] {
            {"tomsmith", "SuperSecretPassword!", "success"},
            {"wronguser", "SuperSecretPassword!", "username"},
            {"tomsmith", "wrongpassword", "password"}
        };
    }

    @Test(dataProvider = "loginData", groups = {"datadriven"})
    public void verifyLoginWithMultipleDataSets(String user, String pass, String expected) {
        LoginPage page = new LoginPage(getDriver()); page.login(user, pass);
        String message = page.getFlashMessage();
        if (expected.equals("success")) {
            Assert.assertTrue(page.isSecureAreaDisplayed());
            Assert.assertTrue(message.contains("You logged into a secure area!"));
        } else if (expected.equals("username")) {
            Assert.assertTrue(message.contains("Your username is invalid!"));
        } else {
            Assert.assertTrue(message.contains("Your password is invalid!"));
        }
    }
}
