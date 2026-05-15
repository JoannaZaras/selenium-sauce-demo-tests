package com.saucedemo.tests;

import com.saucedemo.pages.InventoryPage;
import com.saucedemo.pages.LoginPage;
import com.saucedemo.utils.ConfigReader;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertTrue;

class LoginTest extends BaseTest {

    @Test
    void shouldLoginSuccessfullyWithStandardUser() {
        LoginPage loginPage = new LoginPage(driver);

        InventoryPage inventoryPage = loginPage.login(
                ConfigReader.getProperty("standard_user"),
                ConfigReader.getProperty("password")
        );

        assertTrue(inventoryPage.isProductsPageDisplayed());
    }

    @ParameterizedTest(name = "Should not login with user: {0}")
    @CsvSource({
            "locked_out_user, secret_sauce, Sorry, this user has been locked out",
            "standard_user, wrong_password, Username and password do not match",
            "wrong_user, secret_sauce, Username and password do not match"
    })
    void shouldShowErrorForInvalidLogin(String username, String password, String expectedErrorMessage) {
        LoginPage loginPage = new LoginPage(driver);

        loginPage.login(username, password);

        assertTrue(loginPage.getErrorMessage().contains(expectedErrorMessage));
    }
}