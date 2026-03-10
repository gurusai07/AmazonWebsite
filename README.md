# Amazon Shopping Automation - Cucumber + Playwright + POM

This is a comprehensive test automation framework for Amazon shopping using Cucumber, Java, Playwright, and Page Object Model (POM) pattern.

## Project Structure

```
JavaPrac/
├── src/
│   ├── main/java/com/automation/
│   │   └── Main.java
│   ├── test/
│   │   ├── java/
│   │   │   ├── com/automation/
│   │   │   │   ├── pages/
│   │   │   │   │   ├── BasePage.java           (Base class for all page objects)
│   │   │   │   │   ├── HomePage.java           (Home page POM)
│   │   │   │   │   ├── SearchPage.java         (Search results page POM)
│   │   │   │   │   ├── ProductPage.java        (Product details page POM)
│   │   │   │   │   ├── CartPage.java           (Shopping cart page POM)
│   │   │   │   │   └── AddressPage.java        (Address management page POM)
│   │   │   │   ├── stepdef/
│   │   │   │   │   └── AmazonShoppingSteps.java (Cucumber step definitions)
│   │   │   │   ├── runner/
│   │   │   │   │   └── CucumberRunner.java     (Test runner for Cucumber)
│   │   │   │   └── tests/
│   │   │   │       └── AmazonShoppingTest.java (Standalone test class)
│   │   │   └── Practice/
│   │   │       └── AmazonLaunch.java           (Existing test)
│   │   └── resources/
│   │       └── features/
│   │           └── AmazonShopping.feature      (Cucumber feature file)
├── pom.xml                                      (Maven configuration)
└── README.md                                    (This file)
```

## Features

### Test Scenario
The automation script performs the following steps:

1. **Navigate to Amazon Website** - Opens Amazon.in
2. **Update Address** - Updates delivery address with pincode 500055 (Hyderabad) if not already present
3. **Search iPhone 16** - Searches for iPhone 16 on Amazon
4. **Add iPhone 16 to Cart** - Adds the first iPhone 16 product to the shopping cart
5. **Search MacBook** - Searches for MacBook on Amazon
6. **Add MacBook to Cart** - Adds the first MacBook product to the shopping cart
7. **Verify Cart Contents** - Verifies both products are in the cart
8. **Verify Prices** - Captures and validates all product prices
9. **Assert Prices** - Performs assertions on product prices

## Technologies Used

- **Cucumber** - BDD framework for writing test scenarios in Gherkin language
- **Playwright** - Modern web automation library for browser testing
- **JUnit** - Testing framework for assertions and test execution
- **Maven** - Build and dependency management tool
- **Page Object Model (POM)** - Design pattern for maintaining page elements and methods

## Prerequisites

- Java 11 or higher
- Maven 3.6+
- Internet connection (to access Amazon.in)
- Chrome/Chromium browser

## Installation & Setup

### 1. Install Playwright Browsers
```bash
mvn clean
```

### 2. Build the Project
```bash
mvn clean install
```

## Running the Tests

### Option 1: Run Cucumber Tests
```bash
mvn clean test -Dtest=CucumberRunner
```

### Option 2: Run Standalone Test
```bash
mvn clean test -Dtest=AmazonShoppingTest
```

### Option 3: Run All Tests
```bash
mvn clean test
```

## POM File Configuration

The `pom.xml` includes the following key dependencies:

```xml
<!-- Cucumber Dependencies -->
<dependency>
    <groupId>io.cucumber</groupId>
    <artifactId>cucumber-java</artifactId>
    <version>7.15.0</version>
</dependency>

<!-- Playwright -->
<dependency>
    <groupId>com.microsoft.playwright</groupId>
    <artifactId>playwright</artifactId>
    <version>1.54.0</version>
</dependency>

<!-- JUnit -->
<dependency>
    <groupId>org.junit.jupiter</groupId>
    <artifactId>junit-jupiter</artifactId>
    <version>5.10.2</version>
</dependency>
```

## Feature File

**Location:** `src/test/resources/features/AmazonShopping.feature`

```gherkin
Feature: Amazon Shopping - Add Products to Cart

  Scenario: Add iPhone 16 and MacBook to cart and verify prices
    Given User navigates to Amazon website
    When User updates address to "500055" pincode in Hyderabad if not present
    And User searches for "iPhone 16"
    And User adds the product to cart
    And User searches for "MacBook"
    And User adds the product to cart
    Then User should see both products in cart
    And User should see cart total price
    And Assertions for prices should pass
```

## Page Object Model Classes

### BasePage.java
Base class that contains:
- Common methods for all pages (navigate, click, fill, getText, etc.)
- Playwright Page instance
- Helper methods for element interactions

### HomePage.java
Handles:
- Navigation to Amazon.in
- Account menu interaction
- Product search functionality

### SearchPage.java
Handles:
- Extracting product information from search results
- Clicking on products
- Getting product titles and prices

### ProductPage.java
Handles:
- Getting product details (title, price)
- Adding products to cart
- Setting quantity

### CartPage.java
Handles:
- Navigating to shopping cart
- Getting item count
- Calculating cart subtotal
- Proceeding to checkout

### AddressPage.java
Handles:
- Managing delivery addresses
- Adding new addresses
- Entering pincode
- Checking if address exists

## Step Definitions

**Location:** `com.automation.stepdef.AmazonShoppingSteps`

The step definitions implement all the steps specified in the feature file:
- `@Given` - Setup step (navigate to website)
- `@When` - Action steps (search, update address)
- `@And` - Additional action steps (add to cart)
- `@Then` - Assertion steps (verify cart contents and prices)

### Key Features:
- Captures product titles and prices
- Calculates sum of all product prices
- Performs multiple assertions
- Provides detailed console output for verification
- Uses Before/After hooks for browser setup/teardown

## Test Reports

After running tests, reports are generated in:
- **HTML Report:** `target/cucumber-reports/report.html`
- **JSON Report:** `target/cucumber-reports/report.json`

## Standalone Test Class

**Location:** `com.automation.tests.AmazonShoppingTest`

An alternative test class that can be run directly without Cucumber:
```bash
mvn clean test -Dtest=AmazonShoppingTest
```

This class performs the same operations as the Cucumber test but in a standalone format.

## Test Output

The tests provide detailed console output:

```
========== PRICE ASSERTIONS ==========
iPhone 16 - Title: Apple iPhone 16 ...
iPhone 16 - Price: ₹79999
MacBook - Title: Apple MacBook Air ...
MacBook - Price: ₹99999
Expected Total: ₹179998
Actual Cart Total: ₹179998
=======================================

✓ All price assertions passed successfully!
```

## Assertions

The framework includes the following assertions:

1. **Product Price Assertions** - Verifies iPhone 16 and MacBook prices > 0
2. **Cart Subtotal Assertion** - Verifies cart subtotal > 0
3. **Item Count Assertion** - Verifies at least 2 items in cart
4. **Page Navigation Assertions** - Verifies successful page loads
5. **Element Visibility Assertions** - Verifies required elements are visible

## Error Handling

The framework includes:
- Try-catch blocks for each operation
- Explicit waits for element visibility
- Fallback mechanisms for missing elements
- Detailed error logging

## Troubleshooting

### Issue: "Address form not found"
- Solution: The address update step might be skipped if pincode already exists
- Check: Navigate to https://www.amazon.in/a/addresses/ manually to verify

### Issue: "Product price shows 0"
- Solution: The CSS selector might have changed on Amazon
- Fix: Update the selectors in the respective Page POM class

### Issue: "Cart items not displaying"
- Solution: Wait time might be insufficient
- Fix: Increase wait times in the step definitions

### Issue: "Playwright browser not launching"
- Solution: Browsers might not be installed
- Fix: Run `mvn clean` to download browser binaries

## Future Enhancements

- Add more product searches
- Implement checkout and payment flow
- Add screenshot capture on test failure
- Create custom reports with product images
- Add test data externalization (Excel/JSON)
- Implement parallel test execution
- Add API assertions alongside UI tests

## Contact & Support

For issues or questions, please check the logs in:
- Console output during test execution
- Test reports in `target/cucumber-reports/`

## License

This project is for educational and testing purposes.
