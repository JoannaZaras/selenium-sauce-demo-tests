package com.saucedemo.tests;

import com.saucedemo.driver.DriverFactory;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.openqa.selenium.WebDriver;

public abstract class BaseTest {
    protected WebDriver driver;

    @BeforeEach
    public void setUp() {
        driver = DriverFactory.create(); //each test has its instance of driver
        driver.get("https://saucedemo.com");
    }

    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit(); // We close the browser after each test
        }
    }
}