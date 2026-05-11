package com.saucedemo.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ProductsPage extends BasePage {
    private final By title = By.className("title");

    public ProductsPage(WebDriver driver) {
        super(driver);
    }

    public String getTitle() {
        return waitForElement(title).getText();
    }
}
