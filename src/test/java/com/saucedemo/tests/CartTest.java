package com.saucedemo.tests;

import com.saucedemo.pages.LoginPage;
import com.saucedemo.utils.ConfigReader;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class CartTest extends BaseTest {

    private static final String BACKPACK = "Sauce Labs Backpack";

    @Test
    void shouldAddProductToCart() {
        LoginPage loginPage = new LoginPage(driver);

        var cartPage = loginPage.login(
                        ConfigReader.getProperty("standard_user"),
                        ConfigReader.getProperty("password")
                )
                .addProductToCart(BACKPACK)
                .openCart();

        assertThat(cartPage.isProductDisplayed(BACKPACK)).isTrue();
    }

    @Test
    void shouldRemoveProductFromCart() {
        LoginPage loginPage = new LoginPage(driver);

        var cartPage = loginPage.login(
                        ConfigReader.getProperty("standard_user"),
                        ConfigReader.getProperty("password")
                )
                .addProductToCart(BACKPACK)
                .openCart()
                .removeProduct(BACKPACK);

        assertThat(cartPage.isProductDisplayed(BACKPACK)).isFalse();
    }
}