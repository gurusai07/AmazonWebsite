package com.automation.locators;

/**
 * Locators for Address Management Page
 */
public class AddressPageLocators {
    public static final String ADD_NEW_ADDRESS = "//span[contains(text(), 'Add a new address')]";
    public static final String PINCODE_INPUT = "//input[@id='address-ui-widgets-enterAddressPostalCode']";
    public static final String CHECK_ADDRESS_BUTTON = "//input[@data-testid='address-ui-widgets-form-submit-button']";
    public static final String ADDRESS_FORM = "//div[@id='address-ui-widgets']";
    public static final String SAVED_ADDRESSES = "//div[@class='a-box-inner']";
    public static final String ADDRESS_NAME_INPUT = "//input[@id='address-ui-widgets-enterAddressFullName']";
    public static final String ADDRESS_LINE1_INPUT = "//input[@id='address-ui-widgets-enterAddressLine1']";
    public static final String ADDRESS_STATE_SELECTOR = "//select[@id='address-ui-widgets-enterAddressStateOrRegion']";
    public static final String ADDRESS_CITY_INPUT = "//input[@id='address-ui-widgets-enterAddressCity']";
}
