package com.automation.pages;

import com.microsoft.playwright.Page;

public class AddressPage extends BasePage {
    
    public AddressPage(Page page) {
        super(page);
    }

    // Selectors
    private static final String ADD_NEW_ADDRESS = "//span[contains(text(), 'Add a new address')]";
    private static final String PINCODE_INPUT = "//input[@id='address-ui-widgets-enterAddressPostalCode']";
    private static final String CHECK_ADDRESS_BUTTON = "//input[@data-testid='address-ui-widgets-form-submit-button']";
    private static final String ADDRESS_FORM = "//div[@id='address-ui-widgets']";
    private static final String SAVED_ADDRESSES = "//div[@class='a-box-inner']";

    public void navigateToAddresses() {
        navigate("https://www.amazon.in/a/addresses/");
        page.waitForLoadState();
    }

    public void addNewAddress() {
        try {
            if (isElementVisible(ADD_NEW_ADDRESS)) {
                click(ADD_NEW_ADDRESS);
                page.waitForLoadState();
            }
        } catch (Exception e) {
            System.out.println("Add new address button not found or already on address form");
        }
    }

    public void enterPincode(String pincode) {
        try {
            page.waitForSelector(PINCODE_INPUT, new Page.WaitForSelectorOptions().setTimeout(5000));
            fill(PINCODE_INPUT, pincode);
            page.waitForTimeout(1000);
        } catch (Exception e) {
            System.out.println("Error entering pincode: " + e.getMessage());
        }
    }

    public void checkAddress() {
        try {
            click(CHECK_ADDRESS_BUTTON);
            page.waitForLoadState();
        } catch (Exception e) {
            System.out.println("Error checking address: " + e.getMessage());
        }
    }

    public boolean isPincodeAlreadyPresent(String pincode) {
        try {
            String pageContent = page.content();
            return pageContent.contains(pincode);
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isAddressFormVisible() {
        return isElementVisible(ADDRESS_FORM);
    }
}
