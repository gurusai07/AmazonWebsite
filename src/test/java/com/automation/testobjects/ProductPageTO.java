package com.automation.testobjects;

import com.microsoft.playwright.Page;
import com.automation.locators.ProductPageLocators;

/**
 * Test Object for Product Details Page
 * Contains business logic for product interactions
 */
public class ProductPageTO {
    private Page page;

    public ProductPageTO(Page page) {
        this.page = page;
    }

    /**
     * Get product title
     * @return - Product title
     */
    public String getProductTitle() {
        try {
            page.waitForSelector(ProductPageLocators.PRODUCT_TITLE, 
                new Page.WaitForSelectorOptions().setTimeout(5000));
            return page.textContent(ProductPageLocators.PRODUCT_TITLE);
        } catch (Exception e) {
            System.out.println("Error getting product title: " + e.getMessage());
            return "Title not found";
        }
    }

    /**
     * Get product price
     * @return - Product price as string
     */
    public String getProductPrice() {
        try {
            page.waitForSelector(ProductPageLocators.PRODUCT_PRICE, 
                new Page.WaitForSelectorOptions().setTimeout(5000));
            String priceText = page.textContent(ProductPageLocators.PRODUCT_PRICE);
            if (priceText != null) {
                return priceText.replaceAll("[^0-9.]", "");
            }
        } catch (Exception e) {
            System.out.println("Error getting product price: " + e.getMessage());
        }
        return "0";
    }

    /**
     * Add product to cart
     */
    public void addToCart() {
        try {
            page.waitForSelector(ProductPageLocators.ADD_TO_CART_BUTTON, 
                new Page.WaitForSelectorOptions().setTimeout(5000));
            page.click(ProductPageLocators.ADD_TO_CART_BUTTON);
            page.waitForTimeout(2000);
        } catch (Exception e) {
            System.out.println("Error adding to cart: " + e.getMessage());
        }
    }

    /**
     * Set product quantity
     * @param quantity - Quantity to set
     */
    public void setQuantity(String quantity) {
        try {
            if (page.isVisible(ProductPageLocators.QUANTITY_SELECTOR)) {
                page.click(ProductPageLocators.QUANTITY_SELECTOR);
                page.click("//option[@value='" + quantity + "']");
            }
        } catch (Exception e) {
            System.out.println("Error setting quantity: " + e.getMessage());
        }
    }

    /**
     * Check if add to cart button is visible
     * @return - true if button visible
     */
    public boolean isAddToCartButtonVisible() {
        try {
            return page.isVisible(ProductPageLocators.ADD_TO_CART_BUTTON);
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Get product description
     * @return - Product description text
     */
    public String getProductDescription() {
        try {
            return page.textContent(ProductPageLocators.PRODUCT_DESCRIPTION);
        } catch (Exception e) {
            return "";
        }
    }

    /**
     * Check if add to cart was successful
     * @return - true if confirmation message appears
     */
    public boolean isAddedToCartSuccessfully() {
        try {
            page.waitForSelector(ProductPageLocators.CART_CONFIRMATION, 
                new Page.WaitForSelectorOptions().setTimeout(3000));
            return true;
        } catch (Exception e) {
            return false;
        }
    }
}
