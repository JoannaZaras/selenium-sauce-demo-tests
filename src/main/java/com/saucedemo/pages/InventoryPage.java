package com.saucedemo.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class InventoryPage extends BasePage {
    private final By title = By.className("title");
    private final By cartButton = By.className("shopping_cart_link");
    private final By productsTitle = By.className("title");
    private final By cartBadgeText = By.className("shopping_cart_badge");
    private final By shoppingCartLink = By.className("shopping_cart_link");

    public InventoryPage(WebDriver driver) {
        super(driver);
    }

    public String getTitle() {
        return waitForElement(title).getText();
    }

    public InventoryPage addProductToCart(String productName) {
        click(getAddToCartButton(productName));
        return this; // Zwracamy tę samą stronę, by móc dodawać dalej
    }

    public CartPage openCart() {
        click(cartButton);
        return new CartPage(driver);
    }

    public boolean isProductsPageDisplayed() {
        return driver.findElement(productsTitle).isDisplayed();
    }

    private By getAddToCartButton(String productName) {
        return By.xpath("//div[text()='" + productName + "']/ancestor::div[@class='inventory_item']//button");
    }

    public String getCartBadgeText() {
        return waitForElement(cartBadgeText).getText();
    }

    public void removeProductFromCart(String productName) {
      // driver.findElement().click();
    }

    public boolean isCartBadgeNotDisplayed() {
       return  driver.findElement(shoppingCartLink).getText().isEmpty();
    }
}
