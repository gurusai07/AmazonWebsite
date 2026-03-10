package com.automation.pages;

import com.microsoft.playwright.Page;

public class HomePage extends BasePage {
    
    public HomePage(Page page) {
        super(page);
    }

    // Selectors
    private static final String ACCOUNT_BUTTON = "//a[@id='nav-link-accountList']";
    private static final String ADDRESS_DROPDOWN = "//div[@data-feature-name='cardinal_quicklinks__account-name']";
    private static final String MANAGE_ADDRESSES = "//a[contains(text(), 'Manage Addresses')]";
    private static final String SEARCH_BOX = "//input[@placeholder='Search Amazon.in']";
    private static final String SEARCH_BUTTON = "//input[@value='Go']";

    public void navigateToAmazon() {
        navigate("https://www.amazon.in/");
        page.waitForLoadState();
    }

    public void clickAccountMenu() {
        click(ACCOUNT_BUTTON);
        page.waitForLoadState();
    }

    public void clickManageAddresses() {
        click(MANAGE_ADDRESSES);
        page.waitForLoadState();
    }

    public void searchProduct(String productName) {
        click(SEARCH_BOX);
        fill(SEARCH_BOX, productName);
        click(SEARCH_BUTTON);
        page.waitForLoadState();
    }

    public boolean isLoginRequired() {
        return isElementVisible(ACCOUNT_BUTTON);
    }
}
