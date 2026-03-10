# Enhanced Framework Architecture

## New Modular Structure Overview

The framework has been reorganized to follow **best practices** with clear separation of concerns:

```
java/com/automation/
├── locators/                    (Selectors only)
│   ├── HomePageLocators.java
│   ├── SearchPageLocators.java
│   ├── ProductPageLocators.java
│   ├── CartPageLocators.java
│   └── AddressPageLocators.java
│
├── testobjects/                 (Business Logic - Test Objects)
│   ├── HomePageTO.java
│   ├── SearchPageTO.java
│   ├── ProductPageTO.java
│   ├── CartPageTO.java
│   └── AddressPageTO.java
│
├── pages/                       (Original Page Objects - Optional)
│   ├── BasePage.java
│   ├── HomePage.java
│   ├── SearchPage.java
│   ├── ProductPage.java
│   ├── CartPage.java
│   └── AddressPage.java
│
├── stepdef/                     (Step Definitions - Feature Specific)
│   ├── AmazonShoppingSteps.java (Original - Complete Test)
│   ├── ProductSearchSteps.java  (New - Product Search Tests)
│   ├── CartManagementSteps.java (New - Cart Tests)
│   ├── AddressManagementSteps.java (New - Address Tests)
│   └── PriceValidationSteps.java (New - Price Tests)
│
├── runner/
│   └── CucumberRunner.java
│
├── utils/
│   ├── BrowserManager.java
│   └── TestLogger.java
└── tests/
    └── AmazonShoppingTest.java

resources/features/
├── AmazonShopping.feature       (Original - Complete Test)
├── ProductSearch.feature        (New)
├── AddressManagement.feature    (New)
├── CartManagement.feature       (New)
└── PriceValidation.feature      (New)
```

---

## Architecture Layers

### 1. **Locator Layer** (`locators/` package)
**Purpose:** Store all CSS selectors and XPath locators

**Files:** `*Locators.java`

**Example:**
```java
public class HomePageLocators {
    public static final String SEARCH_BOX = "//input[@placeholder='Search Amazon.in']";
    public static final String SEARCH_BUTTON = "//input[@value='Go']";
}
```

**Benefits:**
- Easy to maintain when UI selectors change
- Single source of truth for locators
- Can be updated without touching business logic

---

### 2. **Business Logic Layer** (`testobjects/` package)
**Purpose:** Contain actual test interactions and operations

**Files:** `*TO.java` (Test Objects)

**Example:**
```java
public class HomePageTO {
    private Page page;
    
    public void searchProduct(String productName) {
        page.click(HomePageLocators.SEARCH_BOX);
        page.fill(HomePageLocators.SEARCH_BOX, productName);
        page.click(HomePageLocators.SEARCH_BUTTON);
    }
}
```

**Benefits:**
- Clear, reusable methods
- Encapsulates business logic
- Uses locators from Layer 1

---

### 3. **Step Definition Layer** (`stepdef/` package)
**Purpose:** Map Gherkin steps to Java implementation

**Files:** `*Steps.java` (Feature-specific)

**Example:**
```java
@When("User searches for {string}")
public void userSearchesFor(String productName) {
    homePageTO.searchProduct(productName);
}
```

**Benefits:**
- Clean, readable test code
- Reuses Test Objects from Layer 2
- Can be used with Cucumber reports

---

### 4. **Feature Definition Layer** (`features/` folder)
**Purpose:** Define test scenarios in Gherkin language

**Files:** `*.feature` (Feature-specific)

**Example:**
```gherkin
Scenario: Search for iPhone 16
    When User searches for "iPhone 16"
    Then Search results should be displayed
```

**Benefits:**
- Non-technical stakeholders can read
- Clear test scenarios
- Cucumber generates reports

---

## How Layers Work Together

```
Feature File (Layer 4)
     ↓
Step Definition (Layer 3) - Maps steps to methods
     ↓
Test Object (Layer 2) - Contains business logic
     ↓
Locator (Layer 1) - Provides selectors
     ↓
Element on Web Page
```

**Example Flow:**
```
Feature: "User searches for iPhone 16"
   ↓
Step: @When "User searches for 'iPhone 16'"
   ↓
Code: homePageTO.searchProduct("iPhone 16")
   ↓
Method: click(HomePageLocators.SEARCH_BOX)
   ↓
Element: Actual search box on Amazon
```

---

## Feature Files and Their Step Definitions

### 1. **ProductSearch.feature** ↔ **ProductSearchSteps.java**
- Scenarios: Product search and details verification
- Tests: Search results, product titles, prices
- Tags: `@search`, `@critical`

### 2. **CartManagement.feature** ↔ **CartManagementSteps.java**
- Scenarios: Add products to cart
- Tests: Item count verification, cart display
- Tags: `@cart`, `@critical`

### 3. **AddressManagement.feature** ↔ **AddressManagementSteps.java**
- Scenarios: Address updates and management
- Tests: Pincode updates, address verification
- Tags: `@address`, `@critical`

### 4. **PriceValidation.feature** ↔ **PriceValidationSteps.java**
- Scenarios: Price capture and validation
- Tests: Price calculations, subtotal verification
- Tags: `@price_validation`, `@calculation`

### 5. **AmazonShopping.feature** ↔ **AmazonShoppingSteps.java** (Original)
- Scenarios: Complete end-to-end shopping test
- Tests: All features combined
- Tags: `@smoke`, `@amazon`, `@shopping`, `@regression`

---

## Running Tests by Feature

### Run All Tests
```bash
mvn test -Dtest=CucumberRunner
```

### Run Specific Feature
```bash
# Product Search tests
mvn test -Dtest=CucumberRunner "-Dcucumber.filter.tags=@search"

# Cart Management tests
mvn test -Dtest=CucumberRunner "-Dcucumber.filter.tags=@cart"

# Address Management tests
mvn test -Dtest=CucumberRunner "-Dcucumber.filter.tags=@address"

# Price Validation tests
mvn test -Dtest=CucumberRunner "-Dcucumber.filter.tags=@price_validation"
```

### Run Multiple Tags
```bash
# Run critical tests
mvn test -Dtest=CucumberRunner "-Dcucumber.filter.tags=@critical"

# Run smoke and regression
mvn test -Dtest=CucumberRunner "-Dcucumber.filter.tags=@smoke or @regression"
```

---

## File Descriptions

### Locator Classes (Layer 1)

| File | Purpose | Contains |
|------|---------|----------|
| `HomePageLocators.java` | Home page selectors | Search box, account button, cart icon |
| `SearchPageLocators.java` | Search results selectors | Product list, prices, ratings |
| `ProductPageLocators.java` | Product detail selectors | Title, price, add to cart button |
| `CartPageLocators.java` | Cart page selectors | Items, subtotal, checkout button |
| `AddressPageLocators.java` | Address form selectors | Pincode input, form fields |

### Test Object Classes (Layer 2)

| File | Purpose | Key Methods |
|------|---------|-------------|
| `HomePageTO.java` | Home page operations | navigateToAmazon(), searchProduct(), getCartItemCount() |
| `SearchPageTO.java` | Search operations | getFirstProductTitle(), getFirstProductPrice(), clickFirstProduct() |
| `ProductPageTO.java` | Product operations | getProductTitle(), getProductPrice(), addToCart() |
| `CartPageTO.java` | Cart operations | navigateToCart(), getCartSubtotal(), getCartItemCount() |
| `AddressPageTO.java` | Address operations | navigateToAddresses(), enterPincode(), checkAddress() |

### Step Definition Classes (Layer 3)

| File | Feature File | Scenarios | Tags |
|------|--------------|-----------|------|
| `ProductSearchSteps.java` | `ProductSearch.feature` | Search & verify products | `@search`, `@critical` |
| `CartManagementSteps.java` | `CartManagement.feature` | Add products to cart | `@cart`, `@critical` |
| `AddressManagementSteps.java` | `AddressManagement.feature` | Update addresses | `@address` |
| `PriceValidationSteps.java` | `PriceValidation.feature` | Calculate & verify prices | `@price_validation` |
| `AmazonShoppingSteps.java` | `AmazonShopping.feature` | Complete shopping flow | `@smoke`, `@regression` |

---

## Advantages of This Architecture

### 1. **Separation of Concerns**
- Locators are separate from business logic
- Business logic is separate from step definitions
- Easy to identify where changes are needed

### 2. **Maintainability**
- Change selectors in one place (locator class)
- Change business logic in another (test object)
- UI changes don't affect test logic

### 3. **Reusability**
- Each test object can be used by multiple step definitions
- Methods in test objects can be combined in different ways
- Locators can be shared across objects

### 4. **Scalability**
- Easy to add new features with minimal changes
- New step definitions reuse existing test objects
- Can organize by functional areas

### 5. **Readability**
- Feature files are clear and understandable
- Method names in test objects describe operations
- Code is self-documented

### 6. **Testability**
- Easy to test individual methods
- Can mock dependencies
- Clear dependencies between layers

---

## Adding New Test Scenarios

### Step 1: Create Feature File
Create `src/test/resources/features/NewFeature.feature`:
```gherkin
@new_feature @test
Feature: New Feature Test

  Scenario: Test scenario
    Given User navigates to Amazon website
    When User performs action
    Then Result should be verified
```

### Step 2: Create Locators (if needed)
Create `src/test/java/com/automation/locators/NewPageLocators.java`:
```java
public class NewPageLocators {
    public static final String ELEMENT = "//selector";
}
```

### Step 3: Create Test Object (if needed)
Create `src/test/java/com/automation/testobjects/NewPageTO.java`:
```java
public class NewPageTO {
    public void methodName() {
        // Implementation
    }
}
```

### Step 4: Create Step Definitions
Create `src/test/java/com/automation/stepdef/NewFeatureSteps.java`:
```java
public class NewFeatureSteps {
    @Given("User navigates to Amazon website")
    public void userNavigatesToAmazonWebsite() {
        // Reuse existing test objects
    }
}
```

### Step 5: Run Tests
```bash
mvn test -Dtest=CucumberRunner "-Dcucumber.filter.tags=@new_feature"
```

---

## Common Methods in Test Objects

### Navigation
```java
navigateToAmazon()
navigateToCart()
navigateToAddresses()
```

### Information Retrieval
```java
getCartItemCount()
getProductTitle()
getProductPrice()
getCartSubtotal()
```

### Interactions
```java
searchProduct(String)
clickFirstProduct()
addToCart()
enterPincode(String)
```

### Verification
```java
isHomePageLoaded()
areSearchResultsDisplayed()
areCartItemsDisplayed()
```

---

## Debugging Tips

### 1. Check Locators
If element not found, update in `*Locators.java`

### 2. Check Test Object Method
If interaction fails, review method in `*TO.java`

### 3. Check Step Definition
If step not recognized, verify in `*Steps.java`

### 4. Check Feature File
If scenario not running, verify tags and syntax in `.feature`

### 5. Enable Logging
Add `System.out.println()` in test objects for debugging

---

## Running Standalone Tests

### Original AmazonShoppingTest
```bash
mvn test -Dtest=AmazonShoppingTest
```

This test includes all features combined and doesn't require feature files.

---

## Test Report Structure

After running tests, reports are generated:
- **HTML Report:** `target/cucumber-reports/report.html`
- **JSON Report:** `target/cucumber-reports/report.json`

Reports include:
- Test execution status
- Feature coverage
- Scenario details
- Step-by-step execution
- Failure details

---

This enhanced architecture provides better organization, maintainability, and scalability for your test automation framework!
