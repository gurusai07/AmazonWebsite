# Quick Reference Guide

## Project Structure at a Glance

```
📁 JavaPrac/
├── 📁 src/test/
│   ├── 📁 java/com/automation/
│   │   ├── 📁 locators/          ← CSS selectors & XPaths only
│   │   ├── 📁 testobjects/       ← Business logic & operations
│   │   ├── 📁 pages/             ← Original page objects
│   │   ├── 📁 stepdef/           ← Feature-specific step definitions
│   │   ├── 📁 runner/            ← Cucumber test runner
│   │   ├── 📁 utils/             ← Helper utilities
│   │   └── 📁 tests/             ← Standalone test classes
│   │
│   └── 📁 resources/features/    ← Feature files (.feature)
│
├── 📄 pom.xml                     ← Maven configuration (updated)
├── 📄 README.md                   ← Original documentation
├── 📄 QUICKSTART.md               ← Quick start guide
├── 📄 EXECUTION_GUIDE.md          ← Execution commands
├── 📄 ARCHITECTURE.md             ← NEW: Architecture details
└── 📄 STRUCTURE_SUMMARY.md        ← NEW: What's new summary
```

---

## What's New (Created for You)

### Feature Files (4 NEW)
| File | Scenarios | Tags |
|------|-----------|------|
| ProductSearch.feature | Search & verify products | `@search`, `@critical` |
| CartManagement.feature | Add products, verify cart | `@cart`, `@critical` |
| AddressManagement.feature | Update addresses | `@address` |
| PriceValidation.feature | Capture & verify prices | `@price_validation` |

### Locator Classes (5 NEW)
```
HomePageLocators.java
SearchPageLocators.java
ProductPageLocators.java
CartPageLocators.java
AddressPageLocators.java
```

### Test Object Classes (5 NEW)
```
HomePageTO.java              (→ HomePageLocators.java)
SearchPageTO.java            (→ SearchPageLocators.java)
ProductPageTO.java           (→ ProductPageLocators.java)
CartPageTO.java              (→ CartPageLocators.java)
AddressPageTO.java           (→ AddressPageLocators.java)
```

### Step Definition Classes (4 NEW)
```
ProductSearchSteps.java      (→ ProductSearch.feature)
CartManagementSteps.java     (→ CartManagement.feature)
AddressManagementSteps.java  (→ AddressManagement.feature)
PriceValidationSteps.java    (→ PriceValidation.feature)
```

---

## Running Tests - Quick Commands

```bash
# All tests
mvn test -Dtest=CucumberRunner

# Specific feature tests
mvn test -Dtest=CucumberRunner "-Dcucumber.filter.tags=@search"
mvn test -Dtest=CucumberRunner "-Dcucumber.filter.tags=@cart"
mvn test -Dtest=CucumberRunner "-Dcucumber.filter.tags=@address"
mvn test -Dtest=CucumberRunner "-Dcucumber.filter.tags=@price_validation"

# Critical tests only
mvn test -Dtest=CucumberRunner "-Dcucumber.filter.tags=@critical"

# Original complete test
mvn test -Dtest=CucumberRunner "-Dcucumber.filter.tags=@amazon"

# Standalone test (no feature file needed)
mvn test -Dtest=AmazonShoppingTest
```

---

## Understanding the 4-Layer Architecture

### Layer 1: Locators (*Locators.java)
```java
// What: Just selectors
public class HomePageLocators {
    public static final String SEARCH_BOX = "//input[@placeholder='Search Amazon.in']";
}
```

### Layer 2: Test Objects (*TO.java)
```java
// What: Business logic using locators
public class HomePageTO {
    public void searchProduct(String productName) {
        page.click(HomePageLocators.SEARCH_BOX);  // Uses Layer 1
        page.fill(HomePageLocators.SEARCH_BOX, productName);
    }
}
```

### Layer 3: Step Definitions (*Steps.java)
```java
// What: Maps feature steps to test object methods
@When("User searches for {string}")
public void userSearchesFor(String productName) {
    homePageTO.searchProduct(productName);  // Uses Layer 2
}
```

### Layer 4: Feature Files (*.feature)
```gherkin
# What: Test scenario in plain language
When User searches for "iPhone 16"
# Calls Layer 3 → Layer 2 → Layer 1
```

---

## When to Edit What

| Need | What to Change | File |
|------|----------------|------|
| Selector not found | Update selector | `*Locators.java` |
| Change how page interacts | Update method | `*TO.java` |
| Add new step language | Add method | `*Steps.java` |
| New test scenario | Add scenario | `*.feature` |
| Change test flow | Update feature | `*.feature` |

---

## File to Method Mapping

```
Feature File               Step Definition Class              Test Object Class
                                                              
ProductSearch.feature  →  ProductSearchSteps.java         →  SearchPageTO
                                                          →  HomePageTO
                          
CartManagement.feature →  CartManagementSteps.java        →  CartPageTO
                                                          →  SearchPageTO
                                                          →  ProductPageTO
                                                          →  HomePageTO

AddressManagement.feature → AddressManagementSteps.java   →  AddressPageTO
                                                          →  HomePageTO

PriceValidation.feature → PriceValidationSteps.java      →  ProductPageTO
                                                          →  SearchPageTO
                                                          →  CartPageTO
                                                          →  HomePageTO
```

---

## Common Test Object Methods

### HomePageTO
```java
navigateToAmazon()              // Goto Amazon
searchProduct(String)           // Search for product
getCartItemCount()              // Get cart count
clickCartIcon()                 // Go to cart
navigateToAddressManagement()   // Go to addresses
```

### SearchPageTO
```java
getFirstProductTitle()          // Get product name
getFirstProductPrice()          // Get product price
clickFirstProduct()             // Click first product
areSearchResultsDisplayed()     // Results visible?
getSearchResultsCount()         // How many results?
```

### ProductPageTO
```java
getProductTitle()               // Get product name
getProductPrice()               // Get product price
addToCart()                     // Add to cart
setQuantity(String)             // Set quantity
isAddToCartButtonVisible()       // Button visible?
```

### CartPageTO
```java
navigateToCart()                // Go to cart
getCartItemCount()              // Get item count
getCartSubtotal()               // Get total price
areCartItemsDisplayed()         // Items visible?
proceedToCheckout()             // Checkout
removeProductFromCart()         // Remove item
```

### AddressPageTO
```java
navigateToAddresses()           // Go to addresses
addNewAddress()                 // Add new address
enterPincode(String)            // Enter pincode
checkAddress()                  // Verify address
isPincodeAlreadyPresent(String) // Pincode exists?
```

---

## Feature Tags for Filtering

```
@smoke              - Basic functionality tests
@critical           - Important/must-pass tests
@regression         - Complete test suite
@amazon             - Amazon-specific tests
@shopping           - Shopping functionality
@search             - Search functionality
@cart               - Cart functionality
@address            - Address functionality
@price_validation   - Price-related tests
@calculation        - Math/calculation tests
```

### Run by Tags
```bash
mvn test -Dtest=CucumberRunner "-Dcucumber.filter.tags=@smoke"
mvn test -Dtest=CucumberRunner "-Dcucumber.filter.tags=@critical"
mvn test -Dtest=CucumberRunner "-Dcucumber.filter.tags=@search or @cart"
mvn test -Dtest=CucumberRunner "-Dcucumber.filter.tags=@search and @critical"
```

---

## How to Add a New Test

### 1. Create Feature File
```gherkin
# File: NewFeature.feature
@new_feature @test
Feature: New Test Feature

  Scenario: Test something
    Given User navigates to Amazon website
    When User does something
    Then Something should happen
```

### 2. Create Step Definition
```java
// File: NewFeatureSteps.java
public class NewFeatureSteps {
    @Given("User navigates to Amazon website")
    public void userNavigates() {
        homePageTO.navigateToAmazon();
    }
    
    @When("User does something")
    public void userDoesSomething() {
        // Use test objects
    }
    
    @Then("Something should happen")
    public void verifyResult() {
        assertTrue(condition);
    }
}
```

### 3. Run Test
```bash
mvn test -Dtest=CucumberRunner "-Dcucumber.filter.tags=@new_feature"
```

---

## How to Update a Selector

### 1. Find Selector
```java
// File: HomePageLocators.java
public static final String SEARCH_BOX = "//input[@placeholder='Search Amazon.in']";
```

### 2. Update Selector
```java
public static final String SEARCH_BOX = "//input[@id='twotabsearchtextbox']";  // New selector
```

### 3. Test Automatically Uses New One
```java
// HomePageTO.java uses: HomePageLocators.SEARCH_BOX
// Automatically uses updated selector
```

---

## Test Execution Results

### Success Output
```
✓ All assertions passed successfully!
✓ Test completed successfully!

BUILD SUCCESS
Tests run: 1, Failures: 0, Errors: 0, Skipped: 0
```

### View HTML Report
```bash
# Windows
start target\cucumber-reports\report.html

# Mac/Linux
open target/cucumber-reports/report.html
```

---

## Troubleshooting Quick Fixes

| Problem | Solution |
|---------|----------|
| Selector not found | Update in `*Locators.java` |
| Step not recognized | Check syntax in `*Steps.java` |
| Scenario not running | Verify tags and syntax in `.feature` |
| Assertion failed | Check logic in `*TO.java` |
| Element not visible | Add wait time in `*TO.java` |

---

## File Count Summary

| Type | Count | Purpose |
|------|-------|---------|
| Locator Classes | 5 | Store selectors |
| Test Objects | 5 | Business logic |
| Step Definitions | 5 | Feature mapping |
| Feature Files | 5 | Test scenarios |
| Page Objects (Original) | 6 | Still available |
| **TOTAL** | **26** | **Complete framework** |

---

## Key Commands

```bash
# Setup
mvn clean install

# Run all tests
mvn test -Dtest=CucumberRunner

# Run specific feature
mvn test -Dtest=CucumberRunner "-Dcucumber.filter.tags=@search"

# Run critical tests
mvn test -Dtest=CucumberRunner "-Dcucumber.filter.tags=@critical"

# View report
start target\cucumber-reports\report.html

# Run standalone test
mvn test -Dtest=AmazonShoppingTest
```

---

## Documentation Quick Links

- **Architecture Details:** See `ARCHITECTURE.md`
- **What's New:** See `STRUCTURE_SUMMARY.md`
- **Running Tests:** See `EXECUTION_GUIDE.md`
- **Getting Started:** See `QUICKSTART.md`
- **Project Overview:** See `README.md`

---

✅ **Framework Ready to Use!**

Start by running:
```bash
mvn clean install
mvn test -Dtest=CucumberRunner
```
