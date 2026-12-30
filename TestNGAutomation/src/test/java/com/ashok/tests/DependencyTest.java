package com.ashok.tests;

import com.ashok.base.BaseTest;
import com.ashok.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class DependencyTest extends BaseTest {
    @Test
    public void loginPageShouldLoad() {
        Assert.assertTrue(new LoginPage(getDriver()).isLoginPageDisplayed());
    }

    @Test(dependsOnMethods = "loginPageShouldLoad")
    public void loginPageShouldHaveExpectedUrl() {
        Assert.assertTrue(getDriver().getCurrentUrl().contains("/login"));
    }
}
