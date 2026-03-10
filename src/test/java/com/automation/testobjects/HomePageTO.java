package com.automation.testobjects;

import com.microsoft.playwright.Page;
import com.automation.locators.HomePageLocators;

/**
 * Test Object for Home Page
 * Contains business logic and interactions for Home Page
 */
public class HomePageTO {
    private Page page;

    public HomePageTO(Page page) {
        this.page = page;
    }

    /**
     * Navigate to Amazon India website
     */
    public void navigateToAmazon() {
        page.navigate("https://www.amazon.in/");
        page.waitForLoadState();
    }

    /**
     * Search for a product
     * @param productName - Product name to search
     */
    public void searchProduct(String productName) {
        page.click(HomePageLocators.SEARCH_BOX);
        page.fill(HomePageLocators.SEARCH_BOX, productName);
        page.click(HomePageLocators.SEARCH_BUTTON);
        page.waitForLoadState();
    }

    /**
     * Click on account menu
     */
    public void clickAccountMenu() {
        page.click(HomePageLocators.ACCOUNT_BUTTON);
        page.waitForLoadState();
    }

    /**
     * Get cart item count
     * @return - Number of items in cart
     */
    public int getCartItemCount() {
        try {
            String countText = page.textContent(HomePageLocators.CART_COUNT);
            if (countText != null) {
                return Integer.parseInt(countText.replaceAll("[^0-9]", ""));
            }
        } catch (Exception e) {
            System.out.println("Error getting cart count: " + e.getMessage());
        }
        return 0;
    }

    /**
     * Click on cart icon to view cart
     */
    public void clickCartIcon() {
        page.click(HomePageLocators.CART_ICON);
        page.waitForLoadState();
    }

    /**
     * Navigate to address management
     */
    public void navigateToAddressManagement() {
        try {
            clickAccountMenu();
            page.waitForTimeout(1000);
            page.click(HomePageLocators.MANAGE_ADDRESSES);
            page.waitForLoadState();
        } catch (Exception e) {
            System.out.println("Error navigating to addresses: " + e.getMessage());
        }
    }

    /**
     * Check if user is on home page
     * @return - true if home page is loaded
     */
    public boolean isHomePageLoaded() {
        return page.url().contains("amazon");
    }
}
