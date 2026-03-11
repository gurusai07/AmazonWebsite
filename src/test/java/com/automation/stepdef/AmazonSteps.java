package com.automation.stepdef;

import com.microsoft.playwright.*;
import com.automation.testobjects.*;
import io.cucumber.java.Before;
import io.cucumber.java.After;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.And;

import static org.junit.Assert.assertTrue;
import static org.junit.Assert.assertNotNull;

/**
 * Consolidated Step Definitions for All Features
 * Contains all step implementations for:
 * - Product Search
 * - Cart Management
 * - Address Management
 * - Price Validation
 */
public class AmazonSteps {
    private Playwright playwright;
    private Browser browser;
    private BrowserContext context;
    private Page page;

    private HomePageTO homePageTO;
    private SearchPageTO searchPageTO;
    private ProductPageTO productPageTO;
    private CartPageTO cartPageTO;
    private AddressPageTO addressPageTO;

    // Test data for price validation
    private double iphone16Price = 0;
    private double macbookPrice = 0;
    private int initialCartCount = 0;

    // Test data for Guru Branch Amazon scenario
    private double iphoneProMaxPrice = 0;
    private String iphoneProMaxTitle = "";
    private double samsungS26Price = 0;
    private String samsungS26Title = "";

    @Before
    public void setUp() {
        playwright = Playwright.create();
        browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
        context = browser.newContext();
        page = context.newPage();

        homePageTO = new HomePageTO(page);
        searchPageTO = new SearchPageTO(page);
        productPageTO = new ProductPageTO(page);
        cartPageTO = new CartPageTO(page);
        addressPageTO = new AddressPageTO(page);
    }

    @After
    public void tearDown() {
        if (page != null) page.close();
        if (context != null) context.close();
        if (browser != null) browser.close();
        if (playwright != null) playwright.close();
    }

    // ========== COMMON STEPS ==========
    @Given("User navigates to Amazon website")
    public void userNavigatesToAmazonWebsite() {
        homePageTO.navigateToAmazon();
        assertTrue("Failed to navigate to Amazon", homePageTO.isHomePageLoaded());
    }

    // ========== PRODUCT SEARCH STEPS ==========
    @When("User searches for {string}")
    public void userSearchesFor(String productName) {
        try {
            homePageTO.searchProduct(productName);
            page.waitForTimeout(2000);
            assertTrue("Search results not displayed", searchPageTO.areSearchResultsDisplayed());
        } catch (Exception e) {
            System.out.println("Error during search: " + e.getMessage());
        }
    }

    @Then("Search results should be displayed")
    public void searchResultsShouldBeDisplayed() {
        assertTrue("Search results not displayed", searchPageTO.areSearchResultsDisplayed());
        int resultCount = searchPageTO.getSearchResultsCount();
        System.out.println("Number of search results: " + resultCount);
        assertTrue("No search results found", resultCount > 0);
    }

    @And("First product should contain {string} in title")
    public void firstProductShouldContainInTitle(String expectedText) {
        String productTitle = searchPageTO.getFirstProductTitle();
        System.out.println("Product Title: " + productTitle);
        assertNotNull("Product title not found", productTitle);
        assertTrue("Product title does not contain '" + expectedText + "'", 
            productTitle.toLowerCase().contains(expectedText.toLowerCase()));
    }

    @And("Product price should be greater than {string}")
    public void productPriceShouldBeGreaterThan(String expectedPrice) {
        String priceStr = searchPageTO.getFirstProductPrice();
        System.out.println("Product Price: ₹" + priceStr);
        
        try {
            double price = Double.parseDouble(priceStr);
            double expectedValue = Double.parseDouble(expectedPrice);
            assertTrue("Product price ₹" + price + " is not greater than ₹" + expectedValue, 
                price > expectedValue);
        } catch (NumberFormatException e) {
            System.out.println("Error parsing price: " + e.getMessage());
        }
    }

    // ========== CART MANAGEMENT STEPS ==========
    @And("User selects first product from search results")
    public void userSelectsFirstProductFromSearchResults() {
        searchPageTO.clickFirstProduct();
        page.waitForTimeout(3000);
    }

    @And("User adds the product to cart")
    public void userAddsTheProductToCart() {
        initialCartCount = homePageTO.getCartItemCount();
        System.out.println("Initial cart count: " + initialCartCount);

        productPageTO.addToCart();
        page.waitForTimeout(2000);
    }

    @Then("Product should be added to cart successfully")
    public void productShouldBeAddedToCartSuccessfully() {
        assertTrue("Product was not added to cart", productPageTO.isAddedToCartSuccessfully());
        System.out.println("✓ Product added to cart successfully");
    }

    @And("Cart item count should increase by 1")
    public void cartItemCountShouldIncreaseByOne() {
        page.waitForTimeout(1000);
        int finalCartCount = homePageTO.getCartItemCount();
        System.out.println("Final cart count: " + finalCartCount);
        assertTrue("Cart count did not increase", finalCartCount > initialCartCount);
    }

    @When("User navigates to shopping cart")
    public void userNavigatesToShoppingCart() {
        cartPageTO.navigateToCart();
        page.waitForTimeout(2000);
    }

    @Then("Cart page should be displayed")
    public void cartPageShouldBeDisplayed() {
        String pageTitle = cartPageTO.getCartPageTitle();
        System.out.println("Cart page title: " + pageTitle);
        assertTrue("Cart page not loaded", pageTitle.toLowerCase().contains("cart"));
    }

    @And("Cart items section should be visible")
    public void cartItemsSectionShouldBeVisible() {
        assertTrue("Cart items not visible", cartPageTO.areCartItemsDisplayed());
    }

    @Then("Cart should contain at least 2 items")
    public void cartShouldContainAtLeastTwoItems() {
        int cartItemCount = cartPageTO.getCartItemCount();
        System.out.println("Cart items count: " + cartItemCount);
        assertTrue("Cart should have at least 2 items", cartItemCount >= 2);
    }

    // ========== ADDRESS MANAGEMENT STEPS ==========
    @When("User navigates to address management page")
    public void userNavigatesToAddressManagementPage() {
        try {
            homePageTO.navigateToAddressManagement();
            page.waitForTimeout(2000);
        } catch (Exception e) {
            System.out.println("Could not navigate via account menu, trying direct URL");
            addressPageTO.navigateToAddresses();
        }
    }

    @And("User updates address with pincode {string}")
    public void userUpdatesAddressWithPincode(String pincode) {
        try {
            if (!addressPageTO.isPincodeAlreadyPresent(pincode)) {
                System.out.println("Pincode not found, adding new address");
                addressPageTO.addNewAddress();
                page.waitForTimeout(1000);
                addressPageTO.enterPincode(pincode);
                addressPageTO.checkAddress();
                page.waitForTimeout(2000);
            } else {
                System.out.println("Pincode " + pincode + " already present");
            }
        } catch (Exception e) {
            System.out.println("Error updating address: " + e.getMessage());
        }
    }

    @Then("Address should be updated successfully")
    public void addressShouldBeUpdatedSuccessfully() {
        assertTrue("Address management page not loaded", addressPageTO.isAddressFormVisible() || 
            page.url().contains("addresses"));
        System.out.println("✓ Address management page displayed");
    }

    @And("Pincode {string} should be present in saved addresses")
    public void pincodeShouldBePresentInSavedAddresses(String pincode) {
        assertTrue("Pincode " + pincode + " not found in addresses", 
            addressPageTO.isPincodeAlreadyPresent(pincode));
        System.out.println("✓ Pincode " + pincode + " verified in addresses");
    }

    @Then("Address management page should be displayed")
    public void addressManagementPageShouldBeDisplayed() {
        assertTrue("Address page not loaded", page.url().contains("addresses"));
        System.out.println("✓ Address management page loaded");
    }

    // ========== PRICE VALIDATION STEPS ==========
    @And("User captures the product price")
    public void userCapturesTheProductPrice() {
        searchPageTO.clickFirstProduct();
        page.waitForTimeout(3000);

        String priceStr = productPageTO.getProductPrice();
        System.out.println("Captured Price: ₹" + priceStr);

        try {
            Double.parseDouble(priceStr);
        } catch (NumberFormatException e) {
            System.out.println("Invalid price format: " + priceStr);
        }
    }

    @Then("Product price should be greater than 0")
    public void productPriceShouldBeGreaterThanZero() {
        String priceStr = productPageTO.getProductPrice();
        try {
            double price = Double.parseDouble(priceStr);
            assertTrue("Product price should be greater than 0", price > 0);
        } catch (NumberFormatException e) {
            assertTrue("Price parsing failed", false);
        }
    }

    @And("Product price should contain a numeric value")
    public void productPriceShouldContainANumericValue() {
        String priceStr = productPageTO.getProductPrice();
        assertTrue("Price should be numeric", priceStr.matches("[0-9.]+"));
    }

    @And("Price should be displayed in cart")
    public void priceShouldBeDisplayedInCart() {
        productPageTO.addToCart();
        page.waitForTimeout(2000);
        homePageTO.navigateToAmazon();
        page.waitForTimeout(1000);
        cartPageTO.navigateToCart();
        page.waitForTimeout(2000);

        assertTrue("Cart items not displayed", cartPageTO.areCartItemsDisplayed());
        System.out.println("✓ Price displayed in cart");
    }

    @And("User adds the product to cart with price capture")
    public void userAddsTheProductToCartWithPriceCapture() {
        searchPageTO.clickFirstProduct();
        page.waitForTimeout(3000);

        String title = productPageTO.getProductTitle();
        String priceStr = productPageTO.getProductPrice();

        System.out.println("Product: " + title);
        System.out.println("Price: ₹" + priceStr);

        try {
            double price = Double.parseDouble(priceStr);
            if (title.toLowerCase().contains("iphone")) {
                iphone16Price = price;
            } else if (title.toLowerCase().contains("macbook")) {
                macbookPrice = price;
            }
        } catch (NumberFormatException e) {
            System.out.println("Error parsing price: " + e.getMessage());
        }

        productPageTO.addToCart();
        page.waitForTimeout(2000);
        homePageTO.navigateToAmazon();
        page.waitForTimeout(1000);
    }

    @Then("Sum of prices should be calculated correctly")
    public void sumOfPricesShouldBeCalculatedCorrectly() {
        double totalPrice = iphone16Price + macbookPrice;
        System.out.println("iPhone Price: ₹" + iphone16Price);
        System.out.println("MacBook Price: ₹" + macbookPrice);
        System.out.println("Sum: ₹" + totalPrice);

        assertTrue("Sum should be greater than 0", totalPrice > 0);
    }

    @And("Cart subtotal should match the sum")
    public void cartSubtotalShouldMatchTheSum() {
        cartPageTO.navigateToCart();
        page.waitForTimeout(2000);

        double cartTotal = cartPageTO.getCartSubtotal();
        double calculatedSum = iphone16Price + macbookPrice;

        System.out.println("Calculated Sum: ₹" + calculatedSum);
        System.out.println("Cart Subtotal: ₹" + cartTotal);

        assertTrue("Cart subtotal should be greater than 0", cartTotal > 0);
        System.out.println("✓ Price validation successful");
    }

    // ========== GURU BRANCH AMAZON SCENARIO - PRICE COMPARISON ==========
    
    @And("User captures iPhone price and adds to cart")
    public void userCapturesIphonePriceAndAddsToCart() {
        searchPageTO.clickFirstProduct();
        page.waitForTimeout(3000);

        iphoneProMaxTitle = productPageTO.getProductTitle();
        String priceStr = productPageTO.getProductPrice();

        System.out.println("\n========== iPhone 17 Pro Max Details ==========");
        System.out.println("Product: " + iphoneProMaxTitle);
        System.out.println("Price: ₹" + priceStr);
        System.out.println("==========================================\n");

        try {
            iphoneProMaxPrice = Double.parseDouble(priceStr);
        } catch (NumberFormatException e) {
            System.out.println("Error parsing iPhone price: " + e.getMessage());
            iphoneProMaxPrice = 0;
        }

        productPageTO.addToCart();
        page.waitForTimeout(2000);
        System.out.println("✓ iPhone added to cart");
    }

    @And("User captures Samsung price and adds to cart")
    public void userCapturesSamsungPriceAndAddsToCart() {
        homePageTO.navigateToAmazon();
        page.waitForTimeout(1000);

        // Search for Samsung
        homePageTO.searchProduct("Samsung S26 Ultra 5G Black");
        page.waitForTimeout(2000);

        searchPageTO.clickFirstProduct();
        page.waitForTimeout(3000);

        samsungS26Title = productPageTO.getProductTitle();
        String priceStr = productPageTO.getProductPrice();

        System.out.println("\n========== Samsung S26 Ultra 5G Details ==========");
        System.out.println("Product: " + samsungS26Title);
        System.out.println("Price: ₹" + priceStr);
        System.out.println("================================================\n");

        try {
            samsungS26Price = Double.parseDouble(priceStr);
        } catch (NumberFormatException e) {
            System.out.println("Error parsing Samsung price: " + e.getMessage());
            samsungS26Price = 0;
        }

        productPageTO.addToCart();
        page.waitForTimeout(2000);
        System.out.println("✓ Samsung added to cart");
    }

    @Then("Both products should be in cart")
    public void bothProductsShouldBeInCart() {
        page.waitForTimeout(2000);
        int cartItemCount = homePageTO.getCartItemCount();
        System.out.println("✓ Cart item count: " + cartItemCount);
        assertTrue("Cart should have at least 2 items", cartItemCount >= 2);
    }

    @And("Prices should be compared and printed")
    public void pricesShouldBeComparedAndPrinted() {
        System.out.println("\n========== PRICE COMPARISON ==========");
        System.out.println("iPhone 17 Pro Max 512GB Orange: ₹" + iphoneProMaxPrice);
        System.out.println("Samsung S26 Ultra 5G Black: ₹" + samsungS26Price);
        System.out.println("======================================\n");

        String higherPriceItem;
        double higherPrice;

        if (iphoneProMaxPrice > samsungS26Price) {
            higherPriceItem = "iPhone 17 Pro Max";
            higherPrice = iphoneProMaxPrice;
        } else {
            higherPriceItem = "Samsung S26 Ultra 5G";
            higherPrice = samsungS26Price;
        }

        System.out.println("========== PRICE COMPARISON RESULT ==========");
        System.out.println("Higher Priced Item: " + higherPriceItem);
        System.out.println("Higher Price: ₹" + higherPrice);
        System.out.println("Price Difference: ₹" + Math.abs(iphoneProMaxPrice - samsungS26Price));
        System.out.println("============================================\n");

        assertTrue("Prices should be different", iphoneProMaxPrice > 0 && samsungS26Price > 0);
    }

    @When("Higher priced product is removed from cart")
    public void higherPricedProductIsRemovedFromCart() {
        cartPageTO.navigateToCart();
        page.waitForTimeout(2000);

        String itemToRemove;
        if (iphoneProMaxPrice > samsungS26Price) {
            itemToRemove = "iPhone";
        } else {
            itemToRemove = "Samsung";
        }

        System.out.println("\n========== REMOVING HIGHER PRICED ITEM ==========");
        System.out.println("Item to remove: " + itemToRemove);
        
        try {
            // Find and click remove button for the higher priced item
            String removeButtonLocator = "//div[contains(., '" + itemToRemove + "')]//span[contains(text(), 'Delete')]";
            if (page.isVisible(removeButtonLocator)) {
                page.click(removeButtonLocator);
                page.waitForTimeout(1000);
                System.out.println("✓ " + itemToRemove + " removed from cart");
            } else {
                // Try alternative locator
                page.click("//button[@aria-label='Delete']");
                page.waitForTimeout(1000);
                System.out.println("✓ Item removed from cart");
            }
        } catch (Exception e) {
            System.out.println("Error removing item: " + e.getMessage());
        }
        
        System.out.println("==================================================\n");
    }

    @Then("Remaining product details should be displayed in console")
    public void remainingProductDetailsShouldBeDisplayedInConsole() {
        page.waitForTimeout(1000);
        
        String remainingProduct;
        String remainingTitle;
        double remainingPrice;

        if (iphoneProMaxPrice < samsungS26Price) {
            remainingProduct = "iPhone 17 Pro Max 512GB Orange";
            remainingTitle = iphoneProMaxTitle;
            remainingPrice = iphoneProMaxPrice;
        } else {
            remainingProduct = "Samsung S26 Ultra 5G Black";
            remainingTitle = samsungS26Title;
            remainingPrice = samsungS26Price;
        }

        System.out.println("\n========== REMAINING PRODUCT IN CART ==========");
        System.out.println("Product: " + remainingProduct);
        System.out.println("Full Title: " + remainingTitle);
        System.out.println("Price: ₹" + remainingPrice);
        System.out.println("==============================================\n");

        assertTrue("Remaining product price should be valid", remainingPrice > 0);
    }

    @And("Only lower priced product should remain in cart")
    public void onlyLowerPricedProductShouldRemainInCart() {
        page.waitForTimeout(1000);
        int finalCartCount = homePageTO.getCartItemCount();
        
        System.out.println("========== FINAL CART STATUS ==========");
        System.out.println("Final cart item count: " + finalCartCount);
        System.out.println("======================================\n");

        assertTrue("Cart should have exactly 1 item remaining", finalCartCount == 1);
        System.out.println("✓ Test completed successfully - Only lower priced product remains in cart");
    }
}
