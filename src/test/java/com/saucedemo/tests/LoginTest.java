package com.saucedemo.tests;

import com.saucedemo.pages.CheckoutPage;
import com.saucedemo.pages.InventoryPage;
import com.saucedemo.pages.LoginPage;
import com.saucedemo.utils.ConfigReader;
import net.datafaker.Faker;
import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.assertThat;

public class LoginTest extends BaseTest {

    @Test
    public void shouldLoginSuccessfully() {
        // Arrange
        // Act
        loginPage.login(ConfigReader.getProperty("standard_user"), ConfigReader.getProperty("password"));
        InventoryPage inventoryPage = new InventoryPage(driver);

        // Assert
        assertThat(inventoryPage.getTitle()).isEqualTo("Products");
    }


    @Test
    public void shouldShowErrorMessageOnInvalidLogin() {
        LoginPage loginPage = new LoginPage(driver);

        loginPage.login("locked_out_user", "secret_sauce");

        String error = loginPage.getErrorMessage();
        assertThat(error).contains("Sorry, this user has been locked out");
    }

    @Test
    public void shouldPurchaseBackpackSuccessfully() {
        Faker faker = new Faker();

        var checkoutPage = loginPage.login(ConfigReader.getProperty("standard_user"), ConfigReader.getProperty("password"))
                .addToCart("Sauce Labs Backpack")
                .goToCart()
                .clickCheckout()
                .fillInformation(faker.name().firstName(), faker.name().lastName(), faker.address().zipCode())
                .finishOrder();

        assertThat(checkoutPage.getConfirmationMessage()).isEqualTo("Thank you for your order!");
    }
}