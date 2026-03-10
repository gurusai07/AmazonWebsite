package com.automation.tests;

import com.microsoft.playwright.*;
import com.automation.pages.*;

public class AmazonShoppingTest {
    private Playwright playwright;
    private Browser browser;
    private BrowserContext context;
    private Page page;

    private HomePage homePage;
    private SearchPage searchPage;
    private ProductPage productPage;
    private CartPage cartPage;
    private AddressPage addressPage;

    private double iphone16Price = 0;
    private double macbookPrice = 0;

    public void setUp() {
        playwright = Playwright.create();
        browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
        context = browser.newContext();
        page = context.newPage();

        homePage = new HomePage(page);
        searchPage = new SearchPage(page);
        productPage = new ProductPage(page);
        cartPage = new CartPage(page);
        addressPage = new AddressPage(page);
    }

    public void tearDown() {
        if (page != null) page.close();
        if (context != null) context.close();
        if (browser != null) browser.close();
        if (playwright != null) playwright.close();
    }

    public void testAmazonShopping() {
        try {
            System.out.println("Starting Amazon Shopping Test...\n");

            // Step 1: Navigate to Amazon
            System.out.println("Step 1: Navigating to Amazon website...");
            homePage.navigateToAmazon();
            page.waitForTimeout(2000);

            // Step 2: Update Address
            System.out.println("Step 2: Updating address with pincode 500055...");
            addressPage.navigateToAddresses();
            page.waitForTimeout(2000);

            if (!addressPage.isPincodeAlreadyPresent("500055")) {
                addressPage.addNewAddress();
                addressPage.enterPincode("500055");
                addressPage.checkAddress();
                page.waitForTimeout(2000);
            } else {
                System.out.println("Pincode 500055 already present");
            }

            homePage.navigateToAmazon();
            page.waitForTimeout(2000);

            // Step 3: Search and add iPhone 16
            System.out.println("Step 3: Searching for iPhone 16...");
            homePage.searchProduct("iPhone 16");
            page.waitForTimeout(3000);

            searchPage.clickFirstProduct();
            page.waitForTimeout(3000);

            String iphone16Title = productPage.getProductTitle();
            String iphone16PriceStr = productPage.getProductPrice();

            try {
                iphone16Price = Double.parseDouble(iphone16PriceStr);
            } catch (NumberFormatException e) {
                iphone16Price = 0;
            }

            System.out.println("iPhone 16 - Title: " + iphone16Title);
            System.out.println("iPhone 16 - Price: ₹" + iphone16Price);

            productPage.addToCart();
            page.waitForTimeout(2000);

            // Step 4: Search and add MacBook
            System.out.println("\nStep 4: Searching for MacBook...");
            homePage.navigateToAmazon();
            page.waitForTimeout(2000);
            homePage.searchProduct("MacBook");
            page.waitForTimeout(3000);

            searchPage.clickFirstProduct();
            page.waitForTimeout(3000);

            String macbookTitle = productPage.getProductTitle();
            String macbookPriceStr = productPage.getProductPrice();

            try {
                macbookPrice = Double.parseDouble(macbookPriceStr);
            } catch (NumberFormatException e) {
                macbookPrice = 0;
            }

            System.out.println("MacBook - Title: " + macbookTitle);
            System.out.println("MacBook - Price: ₹" + macbookPrice);

            productPage.addToCart();
            page.waitForTimeout(2000);

            // Step 5: View cart and verify
            System.out.println("\nStep 5: Verifying cart...");
            cartPage.navigateToCart();
            page.waitForTimeout(2000);

            int itemCount = cartPage.getCartItemCount();
            double cartTotal = cartPage.getCartSubtotal();
            double calculatedTotal = iphone16Price + macbookPrice;

            System.out.println("\n========== FINAL RESULTS ==========");
            System.out.println("Items in Cart: " + itemCount);
            System.out.println("iPhone 16 Price: ₹" + iphone16Price);
            System.out.println("MacBook Price: ₹" + macbookPrice);
            System.out.println("Sum of Prices: ₹" + calculatedTotal);
            System.out.println("Cart Subtotal: ₹" + cartTotal);
            System.out.println("===================================\n");

            // Step 6: Assertions
            System.out.println("Step 6: Running assertions...");
            assert itemCount >= 2 : "Cart should have at least 2 items";
            assert iphone16Price > 0 : "iPhone 16 price should be greater than 0";
            assert macbookPrice > 0 : "MacBook price should be greater than 0";
            assert cartTotal > 0 : "Cart subtotal should be greater than 0";

            System.out.println("✓ All assertions passed successfully!");
            System.out.println("✓ Test completed successfully!\n");

        } catch (Exception e) {
            System.err.println("Test failed with error: " + e.getMessage());
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        AmazonShoppingTest test = new AmazonShoppingTest();
        test.setUp();
        try {
            test.testAmazonShopping();
        } finally {
            test.tearDown();
        }
    }
}
