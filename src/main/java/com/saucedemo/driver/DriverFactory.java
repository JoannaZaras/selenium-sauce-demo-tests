package com.saucedemo.driver;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public class DriverFactory {
    public static WebDriver create() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--start-maximized");
        options.addArguments("--incognito"); // It solves issue with pop-up windows
        options.addArguments("--disable-notifications");

        return new ChromeDriver(options);
    }

}
