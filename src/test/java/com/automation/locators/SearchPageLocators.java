package com.automation.locators;

/**
 * Locators for Search Results Page
 */
public class SearchPageLocators {
    public static final String FIRST_PRODUCT = "//div[@data-component-type='s-search-result'][1]//span[@class='a-size-medium a-color-base a-text-normal']";
    public static final String FIRST_PRODUCT_TITLE = "//div[@data-component-type='s-search-result'][1]//span[@class='a-size-medium a-color-base a-text-normal']";
    public static final String FIRST_PRODUCT_PRICE = "//div[@data-component-type='s-search-result'][1]//span[@class='a-price-whole']";
    public static final String SEARCH_RESULTS = "//div[@data-component-type='s-search-result']";
    public static final String PRODUCT_RATING = "//div[@data-component-type='s-search-result'][1]//span[@aria-label*='out of']";
    public static final String PRODUCT_LINK = "//div[@data-component-type='s-search-result'][1]//a[@class='a-link-normal s-underline-text s-underline-link-text s-link']";
}
