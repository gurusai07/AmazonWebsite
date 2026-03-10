package com.automation.locators;

/**
 * Locators for Product Details Page
 */
public class ProductPageLocators {
    public static final String PRODUCT_TITLE = "//span[@id='productTitle']";
    public static final String PRODUCT_PRICE = "//span[@class='a-price-whole']";
    public static final String ADD_TO_CART_BUTTON = "//input[@id='add-to-cart-button']";
    public static final String QUANTITY_SELECTOR = "//select[@id='quantity']";
    public static final String CART_CONFIRMATION = "//span[contains(text(), 'Added to Basket')]";
    public static final String PRODUCT_DESCRIPTION = "//div[@id='feature-bullets']";
    public static final String PRODUCT_IMAGES = "//div[@class='a-section a-spacing-none imageThumbnail']";
    public static final String RATING_COUNT = "//span[@class='a-size-base']";
}
