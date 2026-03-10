package com.automation.locators;

/**
 * Locators for Shopping Cart Page
 */
public class CartPageLocators {
    public static final String CART_ITEMS = "//div[@data-component-type='s-shopping-cart-item']";
    public static final String CART_ITEM_PRICE = "//span[@class='a-price-whole']";
    public static final String CART_SUBTOTAL = "//div[@class='a-box-inner'][contains(text(), 'Subtotal')]/following-sibling::div//span[@class='a-price-whole']";
    public static final String PROCEED_TO_BUY = "//input[@id='proceedToRetailCheckout']";
    public static final String ITEM_COUNT = "//span[@id='nav-cart-count']";
    public static final String REMOVE_FROM_CART = "//input[@value='Delete']";
    public static final String SAVE_FOR_LATER = "//input[@value='Save for later']";
    public static final String CART_EMPTY_MESSAGE = "//h1[contains(text(), 'Your Amazon Cart is empty')]";
}
