package com.saucedemo.tests;

import com.saucedemo.pages.LoginPage;
import com.saucedemo.utils.ConfigReader;
import net.datafaker.Faker;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class CheckoutTest extends BaseTest {

    @Test
    void shouldCompleteCheckoutSuccessfully() {
        LoginPage loginPage = new LoginPage(driver);
        Faker faker = new Faker();

        String firstName = faker.name().firstName();
        String lastName = faker.name().lastName();
        String postalCode = faker.address().zipCode();

        var checkoutPage = loginPage.login(
                        ConfigReader.getProperty("standard_user"),
                        ConfigReader.getProperty("password")
                )
                .addProductToCart("Sauce Labs Backpack")
                .openCart()
                .goToCheckout()
                .fillCustomerData(firstName, lastName, postalCode)
                .finishOrder();

        assertThat(checkoutPage.getConfirmationMessage())
                .isEqualTo("Thank you for your order!");
    }
}
//https://www.saucedemo.com/checkout-step-two.html