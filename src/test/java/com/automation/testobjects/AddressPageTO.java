package com.automation.testobjects;

import com.microsoft.playwright.Page;
import com.automation.locators.AddressPageLocators;

/**
 * Test Object for Address Management Page
 * Contains business logic for address operations
 */
public class AddressPageTO {
    private Page page;

    public AddressPageTO(Page page) {
        this.page = page;
    }

    /**
     * Navigate to address management page
     */
    public void navigateToAddresses() {
        page.navigate("https://www.amazon.in/a/addresses/");
        page.waitForLoadState();
    }

    /**
     * Click on add new address button
     */
    public void addNewAddress() {
        try {
            if (page.isVisible(AddressPageLocators.ADD_NEW_ADDRESS)) {
                page.click(AddressPageLocators.ADD_NEW_ADDRESS);
                page.waitForLoadState();
            }
        } catch (Exception e) {
            System.out.println("Add new address button not found: " + e.getMessage());
        }
    }

    /**
     * Enter pincode in address form
     * @param pincode - Pincode to enter
     */
    public void enterPincode(String pincode) {
        try {
            page.waitForSelector(AddressPageLocators.PINCODE_INPUT, 
                new Page.WaitForSelectorOptions().setTimeout(5000));
            page.fill(AddressPageLocators.PINCODE_INPUT, pincode);
            page.waitForTimeout(1000);
        } catch (Exception e) {
            System.out.println("Error entering pincode: " + e.getMessage());
        }
    }

    /**
     * Click on check address button
     */
    public void checkAddress() {
        try {
            page.click(AddressPageLocators.CHECK_ADDRESS_BUTTON);
            page.waitForLoadState();
        } catch (Exception e) {
            System.out.println("Error checking address: " + e.getMessage());
        }
    }

    /**
     * Check if pincode is already present
     * @param pincode - Pincode to check
     * @return - true if pincode exists
     */
    public boolean isPincodeAlreadyPresent(String pincode) {
        try {
            String pageContent = page.content();
            return pageContent.contains(pincode);
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Check if address form is visible
     * @return - true if form visible
     */
    public boolean isAddressFormVisible() {
        try {
            return page.isVisible(AddressPageLocators.ADDRESS_FORM);
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Enter full name in address form
     * @param fullName - Full name to enter
     */
    public void enterFullName(String fullName) {
        try {
            page.fill(AddressPageLocators.ADDRESS_NAME_INPUT, fullName);
        } catch (Exception e) {
            System.out.println("Error entering full name: " + e.getMessage());
        }
    }

    /**
     * Enter address line 1
     * @param address - Address line 1
     */
    public void enterAddressLine1(String address) {
        try {
            page.fill(AddressPageLocators.ADDRESS_LINE1_INPUT, address);
        } catch (Exception e) {
            System.out.println("Error entering address: " + e.getMessage());
        }
    }

    /**
     * Enter city name
     * @param city - City name
     */
    public void enterCity(String city) {
        try {
            page.fill(AddressPageLocators.ADDRESS_CITY_INPUT, city);
        } catch (Exception e) {
            System.out.println("Error entering city: " + e.getMessage());
        }
    }
}
