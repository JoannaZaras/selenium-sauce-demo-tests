package com.saucedemo.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class InventoryPage extends BasePage {
    private final By title = By.className("title");
    private final By cartButton = By.className("shopping_cart_link");

    public InventoryPage(WebDriver driver) {
        super(driver);
    }

    public String getTitle() {
        return waitForElement(title).getText();
    }

    public InventoryPage addToCart(String productName) {
        click(getAddToCartButton(productName));
        return this; // Zwracamy tę samą stronę, by móc dodawać dalej
    }

    public CartPage goToCart() {
        click(cartButton);
        return new CartPage(driver);
    }

//    // InventoryPage.java
//    public CartPage goToCart() {
//        WebElement element = driver.findElement(cartButton);
//        ((org.openqa.selenium.JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
//        return new CartPage(driver);
//    }
//
    // Lokator dynamiczny - bardzo ważna umiejętność!
    private By getAddToCartButton(String productName) {
        return By.xpath("//div[text()='" + productName + "']/ancestor::div[@class='inventory_item']//button");
    }
}
