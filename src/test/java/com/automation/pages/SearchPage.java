package com.automation.pages;

import com.microsoft.playwright.Page;

public class SearchPage extends BasePage {
    
    public SearchPage(Page page) {
        super(page);
    }

    // Selectors
    private static final String FIRST_PRODUCT = "//div[@data-component-type='s-search-result'][1]//span[@class='a-size-medium a-color-base a-text-normal']";
    private static final String FIRST_PRODUCT_TITLE = "//div[@data-component-type='s-search-result'][1]//span[@class='a-size-medium a-color-base a-text-normal']";
    private static final String FIRST_PRODUCT_PRICE = "//div[@data-component-type='s-search-result'][1]//span[@class='a-price-whole']";
    private static final String SEARCH_RESULTS = "//div[@data-component-type='s-search-result']";

    public void clickFirstProduct() {
        click(FIRST_PRODUCT);
        page.waitForLoadState();
    }

    public String getFirstProductTitle() {
        return getText(FIRST_PRODUCT_TITLE);
    }

    public String getFirstProductPrice() {
        String priceText = getText(FIRST_PRODUCT_PRICE);
        // Extract numeric value from price
        if (priceText != null) {
            return priceText.replaceAll("[^0-9.]", "");
        }
        return "0";
    }

    public boolean areResultsDisplayed() {
        return isElementVisible(SEARCH_RESULTS);
    }
}
