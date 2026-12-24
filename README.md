# Selenium + Java + TestNG — Saucedemo

![CI](../../actions/workflows/ci.yml/badge.svg)

End-to-end UI tests for [saucedemo.com](https://www.saucedemo.com) using TestNG with `@DataProvider` for parameterised login scenarios. Reports are generated with Maven Surefire and published to GitHub Pages on every push to `main`.

## What it validates

| Suite | Invocations | Scenarios |
|-------|-------------|-----------|
| **LoginMatrixTest** | 7 | All 5 accepted users can log in and add an item to the cart (DataProvider); locked-out user sees error; wrong password shows error |
| **E2ECommerceTest** | 3 | Two-item checkout with order confirmation; cart badge count stays consistent; app-state reset clears the cart badge |

## How it is built

The tests never touch a selector. Each layer has one job:

| Layer | Folder | Job |
|-------|--------|-----|
| **Pages** | `src/main/java/pages/` | The locators and basic actions of one screen |
| **Methods** | `src/test/java/methods/` | What the user does and what we check, in the words of the shop |
| **Context** | `src/test/java/contexts/` | `UiContext`, with the driver, the pages and the accounts |
| **Tests** | `src/test/java/tests/` | TestNG tests that call methods. `BaseUiTest` opens and closes the browser |

The [Playwright](https://github.com/mcello23/playwright-example), [Cypress](https://github.com/mcello23/cypress-typescript-example), [Cypress + Cucumber](https://github.com/mcello23/cypress-with-cucumber-example), [Selenium + JUnit 5](https://github.com/mcello23/selenium-java-example) and [Selenium + TestNG](https://github.com/mcello23/selenium-java-testng-example) starters share these layers, so you can compare the same test in each of them.

## Stack

- Java 17
- Selenium WebDriver 4
- TestNG 7 (with `@DataProvider` for multi-user matrix)
- WebDriverManager
- Maven Surefire HTML report
- Allure results export
- GitHub Actions + GitHub Pages

## Prerequisites

- Java 17+
- Maven 3.8+
- Google Chrome

## Install

Maven downloads all dependencies automatically on first run.

## Run

```bash
# Run all tests via testng.xml
mvn clean test

# Run headful (visible browser)
mvn clean test -Dheadless=false

# Generate Surefire HTML report
mvn surefire-report:report-only
```

Open `target/site/surefire-report.html` to view locally.

## How the DataProvider works

`LoginMatrixTest` uses a `@DataProvider` that feeds each accepted username
(`standard_user`, `problem_user`, `performance_glitch_user`, `error_user`,
`visual_user`) into the same test method. TestNG runs the method once per row,
so a single test definition validates all five user accounts.

## Project structure

```
selenium-java-testng/
├── src/main/java/
│   ├── pages/
│   │   ├── BasePage.java           # Shared waits and utilities
│   │   ├── LoginPage.java
│   │   ├── ProductsPage.java
│   │   ├── CartPage.java
│   │   └── CheckoutPage.java
│   └── utils/
│       ├── Config.java             # Base URL and password, from -D properties
│       └── DriverFactory.java      # Chrome, headless by default
├── src/test/java/
│   ├── contexts/
│   │   └── UiContext.java          # Driver, pages and accounts
│   ├── methods/                    # Auth, Inventory, Cart, Checkout
│   └── tests/
│       ├── BaseUiTest.java         # Browser setup, teardown and final screenshot
│       ├── LoginMatrixTest.java    # DataProvider matrix (5 users)
│       └── E2ECommerceTest.java    # Checkout + cart + reset
├── testng.xml                      # Suite definition
├── pom.xml
└── .github/workflows/ci.yml
```

## CI / GitHub Pages

Every push to `main` and every pull request runs the full TestNG suite. The Surefire HTML report is deployed to GitHub Pages on `main` pushes. Raw artifacts are uploaded on every run.
