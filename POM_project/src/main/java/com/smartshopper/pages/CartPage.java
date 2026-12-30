package com.smartshopper.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

public class CartPage {

    private WebDriverWait wait;

    // Constructor

    public CartPage(WebDriver driver) {

        PageFactory.initElements(driver, this);

        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // WebElements

    @FindBy(className = "title")
    private WebElement lblCartTitle;

    @FindBy(className = "inventory_item_name")
    private List<WebElement> lblCartItemNames;

    @FindBy(className = "inventory_item_price")
    private List<WebElement> lblCartItemPrices;

    @FindBy(className = "cart_quantity")
    private List<WebElement> lblCartItemQuantity;

    @FindBy(css = "button[data-test^='remove']")
    private List<WebElement> btnRemoveItem;

    @FindBy(id = "continue-shopping")
    private WebElement btnContinueShopping;

    @FindBy(id = "checkout")
    private WebElement btnCheckout;

    // Page Actions

    public String getCartTitle() {

        return wait.until(
                ExpectedConditions.visibilityOf(lblCartTitle)
        ).getText();
    }

    public int getCartItemCount() {

        return lblCartItemNames.size();
    }

    public List<String> getCartItemNames() {

        List<String> names = new ArrayList<>();

        for (WebElement item : lblCartItemNames) {

            names.add(item.getText());
        }

        return names;
    }

    public List<Double> getCartItemPrices() {

        List<Double> prices = new ArrayList<>();

        for (WebElement item : lblCartItemPrices) {

            String price = item.getText().replace("$", "");

            prices.add(Double.parseDouble(price));
        }

        return prices;
    }

    public List<Integer> getCartItemQuantities() {

        List<Integer> quantities = new ArrayList<>();

        for (WebElement item : lblCartItemQuantity) {

            quantities.add(
                    Integer.parseInt(item.getText().trim())
            );
        }

        return quantities;
    }

    public void removeCartItem(int index) {

        int previousCount = getCartItemCount();

        wait.until(
                ExpectedConditions.elementToBeClickable(
                        btnRemoveItem.get(index)
                )
        ).click();

        wait.until(driver ->
                getCartItemCount() == previousCount - 1
        );
    }

    public void continueShopping() {

        wait.until(
                ExpectedConditions.elementToBeClickable(
                        btnContinueShopping
                )
        ).click();
    }

    public void clickCheckout() {

        wait.until(
                ExpectedConditions.elementToBeClickable(
                        btnCheckout
                )
        ).click();
    }
}