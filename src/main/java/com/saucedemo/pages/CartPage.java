package com.saucedemo.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class CartPage extends BasePage {
    private final By checkoutButton = By.id("checkout");
    private final By inventoryItemName = By.id("inventory_item_name");

    public CartPage(WebDriver driver) {
        super(driver);
        wait.until(ExpectedConditions.urlContains("cart.html"));
    }

    public CheckoutInformationPage goToCheckout() {
        click(checkoutButton);
        return new CheckoutInformationPage(driver);
    }

    public boolean isProductDisplayed(String productName) {
        By product = By.xpath("//div[@class='inventory_item_name' and text()='" + productName + "']");
        return !driver.findElements(product).isEmpty();
    }

    public CartPage removeProduct(String productName) {
        By removeButton = By.xpath(
                "//div[@class='cart_item'][.//div[text()='" + productName + "']]//button[contains(@id,'remove')]"
        );

        click(removeButton);
        return this;
    }
}
