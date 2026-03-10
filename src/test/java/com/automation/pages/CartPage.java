package com.automation.pages;

import com.microsoft.playwright.Page;
import java.util.List;

public class CartPage extends BasePage {
    
    public CartPage(Page page) {
        super(page);
    }

    // Selectors
    private static final String CART_ITEMS = "//div[@data-component-type='s-shopping-cart-item']";
    private static final String CART_ITEM_PRICE = "//span[@class='a-price-whole']";
    private static final String CART_SUBTOTAL = "//div[@class='a-box-inner'][contains(text(), 'Subtotal')]/following-sibling::div//span[@class='a-price-whole']";
    private static final String PROCEED_TO_BUY = "//input[@id='proceedToRetailCheckout']";
    private static final String ITEM_COUNT = "//span[@id='nav-cart-count']";

    public void navigateToCart() {
        navigate("https://www.amazon.in/gp/cart/view.html");
        page.waitForLoadState();
    }

    public int getCartItemCount() {
        try {
            String countText = getText(ITEM_COUNT);
            if (countText != null) {
                return Integer.parseInt(countText.replaceAll("[^0-9]", ""));
            }
        } catch (Exception e) {
            System.out.println("Error getting cart count: " + e.getMessage());
        }
        return 0;
    }

    public double getCartSubtotal() {
        try {
            String subtotalText = getText(CART_SUBTOTAL);
            if (subtotalText != null) {
                String cleanPrice = subtotalText.replaceAll("[^0-9.]", "");
                return Double.parseDouble(cleanPrice);
            }
        } catch (Exception e) {
            System.out.println("Error getting subtotal: " + e.getMessage());
        }
        return 0.0;
    }

    public boolean areCartItemsDisplayed() {
        return isElementVisible(CART_ITEMS);
    }

    public void proceedToCheckout() {
        click(PROCEED_TO_BUY);
        page.waitForLoadState();
    }

    public String getCartPageTitle() {
        return page.title();
    }
}
