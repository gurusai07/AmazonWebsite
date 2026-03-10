package com.automation.pages;

import com.microsoft.playwright.Page;

public class ProductPage extends BasePage {
    
    public ProductPage(Page page) {
        super(page);
    }

    // Selectors
    private static final String PRODUCT_TITLE = "//span[@id='productTitle']";
    private static final String PRODUCT_PRICE = "//span[@class='a-price-whole']";
    private static final String ADD_TO_CART_BUTTON = "//input[@id='add-to-cart-button']";
    private static final String QUANTITY_SELECTOR = "//select[@id='quantity']";
    private static final String CART_BUTTON_CONFIRMATION = "//span[contains(text(), 'Added to Basket')]";

    public String getProductTitle() {
        try {
            page.waitForSelector(PRODUCT_TITLE, new Page.WaitForSelectorOptions().setTimeout(5000));
            return getText(PRODUCT_TITLE);
        } catch (Exception e) {
            return "Title not found";
        }
    }

    public String getProductPrice() {
        try {
            page.waitForSelector(PRODUCT_PRICE, new Page.WaitForSelectorOptions().setTimeout(5000));
            String priceText = getText(PRODUCT_PRICE);
            if (priceText != null) {
                return priceText.replaceAll("[^0-9.]", "");
            }
        } catch (Exception e) {
            return "0";
        }
        return "0";
    }

    public void addToCart() {
        try {
            page.waitForSelector(ADD_TO_CART_BUTTON, new Page.WaitForSelectorOptions().setTimeout(5000));
            click(ADD_TO_CART_BUTTON);
            page.waitForTimeout(2000);
        } catch (Exception e) {
            System.out.println("Error adding to cart: " + e.getMessage());
        }
    }

    public void setQuantity(String quantity) {
        try {
            if (isElementVisible(QUANTITY_SELECTOR)) {
                click(QUANTITY_SELECTOR);
                click("//option[@value='" + quantity + "']");
            }
        } catch (Exception e) {
            System.out.println("Error setting quantity: " + e.getMessage());
        }
    }

    public boolean isAddToCartButtonVisible() {
        return isElementVisible(ADD_TO_CART_BUTTON);
    }
}
