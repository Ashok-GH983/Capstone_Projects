package com.smartshopper.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

public class ProductsPage {

    private WebDriver driver;
    private WebDriverWait wait;

    // Constructor

    public ProductsPage(WebDriver driver) {

        this.driver = driver;

        PageFactory.initElements(driver, this);

        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // WebElements

    @FindBy(className = "title")
    private WebElement lblProductsTitle;

    @FindBy(className = "product_sort_container")
    private WebElement ddlProductSort;

    @FindBy(className = "inventory_item_name")
    private List<WebElement> lblProductNames;

    @FindBy(className = "inventory_item_price")
    private List<WebElement> lblProductPrices;

    @FindBy(className = "inventory_item_desc")
    private List<WebElement> lblProductDescriptions;

    @FindBy(css = "button[data-test^='add-to-cart']")
    private List<WebElement> btnAddToCart;

    @FindBy(css = "button[data-test^='remove']")
    private List<WebElement> btnRemove;

    @FindBy(className = "shopping_cart_link")
    private WebElement lnkShoppingCart;

    @FindBy(className = "shopping_cart_badge")
    private List<WebElement> lblCartBadge;

    @FindBy(id = "react-burger-menu-btn")
    private WebElement btnMenu;

    // Page Actions

    public String getPageTitle() {

        return wait.until(
                ExpectedConditions.visibilityOf(lblProductsTitle)
        ).getText();
    }

    public int getProductCount() {

        return lblProductNames.size();
    }

    public List<String> getProductNames() {

        List<String> names = new ArrayList<>();

        for (WebElement product : lblProductNames) {

            names.add(product.getText());
        }

        return names;
    }

    public List<Double> getProductPrices() {

        List<Double> prices = new ArrayList<>();

        for (WebElement product : lblProductPrices) {

            String price = product.getText().replace("$", "");

            prices.add(Double.parseDouble(price));
        }

        return prices;
    }

    public List<String> getProductDescriptions() {

        List<String> descriptions = new ArrayList<>();

        for (WebElement product : lblProductDescriptions) {

            descriptions.add(product.getText());
        }

        return descriptions;
    }

    public void sortProducts(String option) {

        Select select = new Select(ddlProductSort);

        select.selectByVisibleText(option);
    }

    public void addProductToCart(int index) {

        int previousCount = getCartCount();

        wait.until(ExpectedConditions.elementToBeClickable(
                btnAddToCart.get(index)
        )).click();

        wait.withMessage("Cart count did not increase after adding product")
                .until(driver -> getCartCount() == previousCount + 1);
    }

    public void removeProduct(int index) {

        btnRemove.get(index).click();
    }

    public int getCartCount() {

        if (lblCartBadge.isEmpty()) {

            return 0;
        }

        return Integer.parseInt(
                lblCartBadge.get(0).getText()
        );
    }

    public void openCart() {

        lnkShoppingCart.click();
    }

    public void openMenu() {

        btnMenu.click();
    }
}