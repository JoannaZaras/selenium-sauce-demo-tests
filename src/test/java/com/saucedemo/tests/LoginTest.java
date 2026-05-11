package com.saucedemo.tests;

import com.saucedemo.pages.LoginPage;
import com.saucedemo.pages.ProductsPage;
import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.assertThat;

public class LoginTest extends BaseTest {

    @Test
    public void shouldLoginSuccessfully() {
        // Arrange
        LoginPage loginPage = new LoginPage(driver);

        // Act
        loginPage.login("standard_user", "secret_sauce");
        ProductsPage productsPage = new ProductsPage(driver);

        // Assert
        assertThat(productsPage.getTitle()).isEqualTo("Products");
    }


    @Test
    public void shouldShowErrorMessageOnInvalidLogin() {
        LoginPage loginPage = new LoginPage(driver);

        loginPage.login("locked_out_user", "secret_sauce");

        String error = loginPage.getErrorMessage();
        assertThat(error).contains("Sorry, this user has been locked out");
    }
}