package com.smartshopper.tests;

import com.smartshopper.pages.ProductsPage;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ProductsTest extends BaseTest {

    private ProductsPage productsPage;

    @BeforeClass
    public void initializeProductsPage() {

        productsPage = new ProductsPage(driver);
    }

    @Test(groups = "products", dependsOnGroups = "login")
    public void verifyProductsTitle() {

        Assert.assertEquals(
                productsPage.getPageTitle(),
                "Products"
        );
    }

    @Test(groups = "products",
            dependsOnMethods = "verifyProductsTitle")
    public void verifyProductNames() {

        Assert.assertEquals(
                productsPage.getProductCount(), 6
        );

        List<String> names = productsPage.getProductNames();

        for (String name : names) {

            System.out.println(name);

            Assert.assertFalse(name.isBlank());
        }
    }

    @Test(groups = "products",
            dependsOnMethods = "verifyProductNames")
    public void verifyProductPrices() {

        List<Double> prices = productsPage.getProductPrices();

        Assert.assertEquals(prices.size(), 6);

        for (Double price : prices) {

            System.out.println(price);

            Assert.assertTrue(price > 0);
        }
    }

    @Test(groups = "products",
            dependsOnMethods = "verifyProductPrices")
    public void verifyPriceSorting() {

        List<Double> expectedPrices =
                new ArrayList<>(productsPage.getProductPrices());

        Collections.sort(expectedPrices);

        productsPage.sortProducts("Price (low to high)");

        List<Double> actualPrices =
                productsPage.getProductPrices();

        Assert.assertEquals(actualPrices, expectedPrices);
    }

    @Test(groups = "products",
            dependsOnMethods = "verifyPriceSorting")
    public void verifyAddToCart() {

        Assert.assertEquals(productsPage.getCartCount(), 0);

        productsPage.addProductToCart(0);

        Assert.assertEquals(productsPage.getCartCount(), 1);

        productsPage.addProductToCart(0);

        Assert.assertEquals(productsPage.getCartCount(), 2);
    }

    @Test(groups = "products",
            dependsOnMethods = "verifyAddToCart")
    public void verifyRemoveProduct() {

        productsPage.removeProduct(0);

        Assert.assertEquals(productsPage.getCartCount(), 1);
    }
}