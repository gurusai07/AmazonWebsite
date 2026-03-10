package com.automation.testobjects;

import com.microsoft.playwright.Page;
import com.automation.locators.SearchPageLocators;

/**
 * Test Object for Search Results Page
 * Contains business logic for searching and selecting products
 */
public class SearchPageTO {
    private Page page;

    public SearchPageTO(Page page) {
        this.page = page;
    }

    /**
     * Get first product title from search results
     * @return - Product title
     */
    public String getFirstProductTitle() {
        try {
            page.waitForSelector(SearchPageLocators.FIRST_PRODUCT_TITLE, 
                new Page.WaitForSelectorOptions().setTimeout(5000));
            return page.textContent(SearchPageLocators.FIRST_PRODUCT_TITLE);
        } catch (Exception e) {
            System.out.println("Error getting product title: " + e.getMessage());
            return "";
        }
    }

    /**
     * Get first product price
     * @return - Product price as string
     */
    public String getFirstProductPrice() {
        try {
            String priceText = page.textContent(SearchPageLocators.FIRST_PRODUCT_PRICE);
            if (priceText != null) {
                return priceText.replaceAll("[^0-9.]", "");
            }
        } catch (Exception e) {
            System.out.println("Error getting product price: " + e.getMessage());
        }
        return "0";
    }

    /**
     * Click on first product from search results
     */
    public void clickFirstProduct() {
        try {
            page.click(SearchPageLocators.FIRST_PRODUCT);
            page.waitForLoadState();
        } catch (Exception e) {
            System.out.println("Error clicking product: " + e.getMessage());
        }
    }

    /**
     * Check if search results are displayed
     * @return - true if results present
     */
    public boolean areSearchResultsDisplayed() {
        try {
            return page.isVisible(SearchPageLocators.SEARCH_RESULTS);
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Get number of search results
     * @return - Count of results
     */
    public int getSearchResultsCount() {
        try {
            return page.locator(SearchPageLocators.SEARCH_RESULTS).count();
        } catch (Exception e) {
            return 0;
        }
    }

    /**
     * Get product rating
     * @return - Rating text
     */
    public String getFirstProductRating() {
        try {
            return page.textContent(SearchPageLocators.PRODUCT_RATING);
        } catch (Exception e) {
            return "";
        }
    }
}
