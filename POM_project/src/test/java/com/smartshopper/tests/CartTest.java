package com.smartshopper.tests;

import com.smartshopper.pages.CartPage;
import com.smartshopper.pages.ProductsPage;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.List;

public class CartTest extends BaseTest {

    private CartPage cartPage;
    private ProductsPage productsPage;

    @BeforeClass
    public void initializeCartPage() {

        cartPage = new CartPage(driver);

        productsPage = new ProductsPage(driver);
    }

    @Test(groups = "cart",
            dependsOnGroups = "products")
    public void verifyCartTitle() {

        productsPage.openCart();

        Assert.assertEquals(
                cartPage.getCartTitle(),
                "Your Cart"
        );
    }

    @Test(groups = "cart",
            dependsOnMethods = "verifyCartTitle")
    public void verifyCartProductDetails() {

        Assert.assertEquals(
                cartPage.getCartItemCount(), 1
        );

        List<String> names = cartPage.getCartItemNames();

        Assert.assertEquals(
                names.get(0),
                "Sauce Labs Bike Light"
        );
    }

    @Test(groups = "cart",
            dependsOnMethods = "verifyCartProductDetails")
    public void verifyCartPriceAndQuantity() {

        List<Double> prices =
                cartPage.getCartItemPrices();

        List<Integer> quantities =
                cartPage.getCartItemQuantities();

        Assert.assertEquals(
                prices.get(0).doubleValue(), 9.99, 0.001
        );

        Assert.assertEquals(
                quantities.get(0).intValue(), 1
        );
    }

    @Test(groups = "cart",
            dependsOnMethods = "verifyCartPriceAndQuantity")
    public void verifyRemoveCartItem() {

        cartPage.removeCartItem(0);

        Assert.assertEquals(
                cartPage.getCartItemCount(), 0
        );
    }

    @Test(groups = "cart",
            dependsOnMethods = "verifyRemoveCartItem")
    public void verifyContinueShoppingAndCheckout() {

        cartPage.continueShopping();

        Assert.assertEquals(
                productsPage.getPageTitle(),
                "Products"
        );

        List<String> names = productsPage.getProductNames();

        int index = names.indexOf("Sauce Labs Bike Light");

        Assert.assertTrue(
                index >= 0,
                "Bike Light product was not found"
        );

        productsPage.addProductToCart(index);

        Assert.assertEquals(
                productsPage.getCartCount(), 1
        );

        productsPage.openCart();

        Assert.assertEquals(
                cartPage.getCartTitle(),
                "Your Cart"
        );

        Assert.assertEquals(
                cartPage.getCartItemNames().get(0),
                "Sauce Labs Bike Light"
        );

        cartPage.clickCheckout();

        WebDriverWait wait =
                new WebDriverWait(driver, Duration.ofSeconds(10));

        wait.until(
                ExpectedConditions.urlContains(
                        "checkout-step-one.html"
                )
        );

        Assert.assertEquals(
                driver.getCurrentUrl(),
                "https://www.saucedemo.com/checkout-step-one.html"
        );
    }
}