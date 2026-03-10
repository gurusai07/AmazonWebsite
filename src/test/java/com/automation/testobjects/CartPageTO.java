package com.automation.testobjects;

import com.microsoft.playwright.Page;
import com.automation.locators.CartPageLocators;

/**
 * Test Object for Shopping Cart Page
 * Contains business logic for cart operations
 */
public class CartPageTO {
    private Page page;

    public CartPageTO(Page page) {
        this.page = page;
    }

    /**
     * Navigate to shopping cart
     */
    public void navigateToCart() {
        page.navigate("https://www.amazon.in/gp/cart/view.html");
        page.waitForLoadState();
    }

    /**
     * Get cart item count
     * @return - Number of items in cart
     */
    public int getCartItemCount() {
        try {
            String countText = page.textContent(CartPageLocators.ITEM_COUNT);
            if (countText != null) {
                return Integer.parseInt(countText.replaceAll("[^0-9]", ""));
            }
        } catch (Exception e) {
            System.out.println("Error getting cart count: " + e.getMessage());
        }
        return 0;
    }

    /**
     * Get cart subtotal
     * @return - Subtotal as double
     */
    public double getCartSubtotal() {
        try {
            String subtotalText = page.textContent(CartPageLocators.CART_SUBTOTAL);
            if (subtotalText != null) {
                String cleanPrice = subtotalText.replaceAll("[^0-9.]", "");
                return Double.parseDouble(cleanPrice);
            }
        } catch (Exception e) {
            System.out.println("Error getting subtotal: " + e.getMessage());
        }
        return 0.0;
    }

    /**
     * Check if cart items are displayed
     * @return - true if items present
     */
    public boolean areCartItemsDisplayed() {
        try {
            return page.isVisible(CartPageLocators.CART_ITEMS);
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Proceed to checkout
     */
    public void proceedToCheckout() {
        try {
            page.click(CartPageLocators.PROCEED_TO_BUY);
            page.waitForLoadState();
        } catch (Exception e) {
            System.out.println("Error proceeding to checkout: " + e.getMessage());
        }
    }

    /**
     * Remove product from cart
     */
    public void removeProductFromCart() {
        try {
            page.click(CartPageLocators.REMOVE_FROM_CART);
            page.waitForTimeout(1000);
        } catch (Exception e) {
            System.out.println("Error removing product: " + e.getMessage());
        }
    }

    /**
     * Get cart page title
     * @return - Page title
     */
    public String getCartPageTitle() {
        return page.title();
    }

    /**
     * Check if cart is empty
     * @return - true if cart is empty
     */
    public boolean isCartEmpty() {
        try {
            return page.isVisible(CartPageLocators.CART_EMPTY_MESSAGE);
        } catch (Exception e) {
            return false;
        }
    }
}
