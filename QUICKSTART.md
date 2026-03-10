# Quick Start Guide

## Setup Instructions

### 1. Prerequisites
- Java 11+ installed
- Maven 3.6+ installed
- Git (optional)

### 2. Download Playwright Browsers
```bash
cd c:\Users\nanubala.guru.sai\JavaPrac
mvn clean
```

This will download Chromium, Firefox, and WebKit browsers.

### 3. Install Dependencies
```bash
mvn install
```

### 4. Run Tests

#### Option A: Run Cucumber BDD Tests
```bash
mvn test -Dtest=CucumberRunner
```

#### Option B: Run Standalone Test
```bash
mvn test -Dtest=AmazonShoppingTest
```

#### Option C: Run from IDE
- Right-click on `CucumberRunner.java` or `AmazonShoppingTest.java`
- Select "Run" or "Debug"

## Project Files Created

### Feature Files
- `src/test/resources/features/AmazonShopping.feature` - BDD test scenarios

### Page Object Model Classes
- `src/test/java/com/automation/pages/BasePage.java` - Base class for all pages
- `src/test/java/com/automation/pages/HomePage.java` - Amazon home page
- `src/test/java/com/automation/pages/SearchPage.java` - Product search results
- `src/test/java/com/automation/pages/ProductPage.java` - Product details page
- `src/test/java/com/automation/pages/CartPage.java` - Shopping cart page
- `src/test/java/com/automation/pages/AddressPage.java` - Address management

### Test Classes
- `src/test/java/com/automation/stepdef/AmazonShoppingSteps.java` - Cucumber step definitions
- `src/test/java/com/automation/tests/AmazonShoppingTest.java` - Standalone test class
- `src/test/java/com/automation/runner/CucumberRunner.java` - Cucumber test runner

### Utility Classes
- `src/test/java/com/automation/utils/BrowserManager.java` - Browser management utility
- `src/test/java/com/automation/utils/TestLogger.java` - Logging utility

### Configuration Files
- `pom.xml` - Maven configuration with dependencies
- `cucumber.properties` - Cucumber configuration
- `README.md` - Comprehensive documentation

## Test Execution Flow

```
1. Launch Playwright Browser (Chromium)
   ↓
2. Navigate to Amazon.in
   ↓
3. Update address with pincode 500055
   ↓
4. Search for "iPhone 16"
   ↓
5. Add iPhone 16 to cart (capture price)
   ↓
6. Search for "MacBook"
   ↓
7. Add MacBook to cart (capture price)
   ↓
8. Navigate to cart
   ↓
9. Verify cart items (count ≥ 2)
   ↓
10. Verify prices and cart total
    ↓
11. Assert all price validations
    ↓
12. Print summary report
    ↓
13. Close browser
```

## Expected Output

```
========== FINAL RESULTS ==========
Items in Cart: 2
iPhone 16 Price: ₹79999
MacBook Price: ₹99999
Sum of Prices: ₹179998
Cart Subtotal: ₹179998
===================================

Step 6: Running assertions...
✓ All assertions passed successfully!
✓ Test completed successfully!
```

## Test Reports

After running tests, find reports at:
- **Cucumber HTML Report:** `target/cucumber-reports/report.html`
- **Cucumber JSON Report:** `target/cucumber-reports/report.json`

Open `report.html` in a browser to see detailed test results.

## Customization

### Change Product Names
Edit `src/test/resources/features/AmazonShopping.feature`:
```gherkin
And User searches for "Your Product"
```

### Change Pincode
Edit step in feature file or properties file:
```properties
pincode=500055
```

### Change Browser
Set JVM property before running:
```bash
mvn test -Dbrowser=firefox -Dtest=CucumberRunner
```

### Enable Headless Mode
```bash
mvn test -Dheadless=true -Dtest=CucumberRunner
```

## Troubleshooting

### Issue: Test hangs at address page
**Solution:** Address page might require login. The test will skip if not logged in.

### Issue: Product price shows 0
**Solution:** Amazon website structure may have changed. Update CSS selectors in ProductPage.java

### Issue: "Could not find Browser"
**Solution:** Run `mvn clean` to download Playwright browsers

### Issue: "Permission denied" (on Mac/Linux)
**Solution:** Grant execute permissions: `chmod +x ~/.cache/ms-playwright/chromium-*/chromium`

## Next Steps

1. Run the tests with: `mvn test -Dtest=CucumberRunner`
2. Check console output for test results
3. View HTML report in browser
4. Customize selectors if Amazon website structure changes
5. Add more products/test scenarios as needed

## Support

- Check README.md for detailed documentation
- Review logs in console for error details
- Check Cucumber report in target/ directory
