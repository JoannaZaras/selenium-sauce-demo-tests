package com.saucedemo.tests;

import com.saucedemo.driver.DriverFactory;
import com.saucedemo.pages.LoginPage;
import com.saucedemo.utils.ConfigReader;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.openqa.selenium.WebDriver;

public abstract class BaseTest {
    protected WebDriver driver;
    protected LoginPage loginPage;

    @BeforeEach
    public void setUp() {
        driver = DriverFactory.create(); //each test has its instance of driver
        driver.get(ConfigReader.getProperty("url"));

        //Login page is initialized here. It behaves as a fixture in Playwright
        loginPage = new LoginPage(driver);
    }

    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit(); // We close the browser after each test
        }
    }
}