package com.ashok.tests;

import com.ashok.base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class AnnotationDemoTest extends BaseTest {
    @Test(invocationCount = 2, timeOut = 10000, groups = {"demo"})
    public void repeatableTimedTest() { Assert.assertTrue(getDriver().getTitle().contains("The Internet")); }

    @Test(groups = {"demo"})
    public void hardAssertExample() { Assert.assertEquals(2 + 2, 4, "Hard assertion stops the test on failure"); }

    @Test(groups = {"demo"})
    public void softAssertExample() {
        SoftAssert soft = new SoftAssert();
        soft.assertTrue(true, "First soft assertion");
        soft.assertEquals("TestNG", "TestNG", "Second soft assertion");
        soft.assertAll();
    }
}
