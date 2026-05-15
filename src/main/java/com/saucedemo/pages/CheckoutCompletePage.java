package com.saucedemo.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CheckoutCompletePage extends BasePage {
    private final By completeHeader = By.className("complete-header");

    public CheckoutCompletePage(WebDriver driver) {
        super(driver);
    }

    private By titleLocator = By.id("title");


    public String getConfirmationMessage() {
        return waitForElement(completeHeader).getText();
    }
}
