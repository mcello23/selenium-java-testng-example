# Selenium + Java + TestNG — Saucedemo

![CI](../../actions/workflows/ci.yml/badge.svg)

End-to-end UI tests for [saucedemo.com](https://www.saucedemo.com) using TestNG with `@DataProvider` for parameterised login scenarios. Reports are generated with Maven Surefire and published to GitHub Pages on every push to `main`.

## What it validates

| Suite | Invocations | Scenarios |
|-------|-------------|-----------|
| **LoginMatrixTest** | 7 | All 5 accepted users can log in and add an item to the cart (DataProvider); locked-out user sees error; wrong password shows error |
| **E2ECommerceTest** | 3 | Two-item checkout with order confirmation; cart badge count stays consistent; app-state reset clears the cart badge |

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
├── src/test/java/
│   ├── pages/
│   │   ├── BasePage.java
│   │   ├── LoginPage.java
│   │   ├── ProductsPage.java
│   │   ├── CartPage.java
│   │   └── CheckoutPage.java
│   └── tests/
│       ├── LoginMatrixTest.java    # DataProvider matrix (5 users)
│       └── E2ECommerceTest.java    # Checkout + cart + reset
├── testng.xml                      # Suite definition
└── .github/workflows/ci.yml
```

## CI / GitHub Pages

Every push to `main` and every pull request runs the full TestNG suite. The Surefire HTML report is deployed to GitHub Pages on `main` pushes. Raw artifacts are uploaded on every run.
