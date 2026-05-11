package com.saucedemo.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CheckoutPage extends BasePage {
    private final By firstNameInput = By.id("first-name");
    private final By lastNameInput = By.id("last-name");
    private final By postalCodeInput = By.id("postal-code");
    private final By continueButton = By.id("continue");
    private final By finishButton = By.id("finish");
    private final By completeHeader = By.className("complete-header");

    public CheckoutPage(WebDriver driver) {
        super(driver);
    }

    public CheckoutPage fillInformation(String fName, String lName, String zip) {
        type(firstNameInput, fName);
        type(lastNameInput, lName);
        type(postalCodeInput, zip);
        click(continueButton);
        return this;
    }

    public CheckoutPage finishOrder() {
        click(finishButton);
        return this;
    }

    public String getConfirmationMessage() {
        return waitForElement(completeHeader).getText();
    }
}
