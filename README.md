# Selenium SauceDemo Tests

Small UI test automation project for SauceDemo using Selenium WebDriver and Java.

## Tech stack

- Java 21
- Selenium WebDriver
- JUnit 5
- Maven

## Project structure

```text
src/main/java
 ├── driver/
 ├── pages/
 └── utils/

src/test/java
 └── tests/
```

## Features

- Page Object Model (POM)
- explicit waits
- reusable BasePage methods
- DriverFactory for browser setup
- configuration via `config.properties`

## Running tests

```bash
mvn clean test
```

## Notes

The repository was created mainly to compare Selenium WebDriver with Playwright and Selenide approaches.