package com.saucedemo.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CheckoutInformationPage extends BasePage{
    private WebDriver driver;
    private final By firstNameInput = By.id("first-name");
    private final By lastNameInput = By.id("last-name");
    private final By postalCodeInput = By.id("postal-code");
    private final By continueButton = By.id("continue");


    public CheckoutInformationPage(WebDriver driver) {
        super(driver);
        this.driver = driver;
    }


    public CheckoutOverviewPage fillCustomerData(String fName, String lName, String zip) {
        type(firstNameInput, fName);
        type(lastNameInput, lName);
        type(postalCodeInput, zip);
        click(continueButton);
        return new CheckoutOverviewPage(driver);
    }

//    public CheckoutOverviewPage continueCheckout() {
//        click(continueButton);
//        return new CheckoutOverviewPage(driver);
//    }
}
