@smoke @amazon @shopping @regression
Feature: Amazon Shopping - Complete Test Suite

  # ========== PRODUCT SEARCH SCENARIOS ==========
  @search @critical
  Scenario: Search for iPhone 16 and verify product details
    Given User navigates to Amazon website
    When User searches for "iPhone 16"
    Then Search results should be displayed
    And First product should contain "iPhone" in title
    And Product price should be greater than "50000"

  @search @macbook
  Scenario: Search for MacBook and verify details
    Given User navigates to Amazon website
    When User searches for "MacBook"
    Then Search results should be displayed
    And First product should contain "MacBook" in title

  # ========== CART MANAGEMENT SCENARIOS ==========
  @add_to_cart @critical
  Scenario: Add product to cart and verify
    Given User navigates to Amazon website
    When User searches for "iPhone 16"
    And User selects first product from search results
    And User adds the product to cart
    Then Product should be added to cart successfully
    And Cart item count should increase by 1

  @cart_view
  Scenario: View shopping cart contents
    Given User navigates to Amazon website
    When User navigates to shopping cart
    Then Cart page should be displayed
    And Cart items section should be visible

  @multiple_products @critical
  Scenario: Add multiple products to cart
    Given User navigates to Amazon website
    When User searches for "iPhone 16"
    And User adds the product to cart
    When User searches for "MacBook"
    And User adds the product to cart
    Then Cart should contain at least 2 items

  # ========== ADDRESS MANAGEMENT SCENARIOS ==========
  @address_update @critical
  Scenario: Update delivery address with specific pincode
    Given User navigates to Amazon website
    When User navigates to address management page
    And User updates address with pincode "500055"
    Then Address should be updated successfully
    And Pincode "500055" should be present in saved addresses

  @address_check
  Scenario: Verify address already exists
    Given User navigates to Amazon website
    When User navigates to address management page
    Then Address management page should be displayed

  # ========== PRICE VALIDATION SCENARIOS ==========
  @price_check @critical
  Scenario: Validate product prices are captured correctly
    Given User navigates to Amazon website
    When User searches for "iPhone 16"
    And User captures the product price
    Then Product price should be greater than 0
    And Product price should contain a numeric value
    And Price should be displayed in cart

  @price_sum @calculation
  Scenario: Calculate and verify total price
    Given User navigates to Amazon website
    When User searches for "iPhone 16"
    And User adds the product to cart with price capture
    When User searches for "MacBook"
    And User adds the product to cart with price capture
    Then Sum of prices should be calculated correctly
    And Cart subtotal should match the sum
