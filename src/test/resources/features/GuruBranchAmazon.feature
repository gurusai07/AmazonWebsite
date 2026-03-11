@guru_branch @amazon @shopping
Feature: Guru Branch Amazon - Advanced Shopping Scenarios

  # ========== MULTI PRODUCT PRICE COMPARISON & REMOVAL ==========
  @multi_product_price_comparison @critical
  Scenario: Search iPhone 17 Pro Max and Samsung S26 - Compare prices and remove higher priced item
    Given User navigates to Amazon website
    When User searches for "iPhone 17 Pro Max 512GB Orange"
    And User captures iPhone price and adds to cart
    And User searches for "Samsung S26 Ultra 5G Black"
    And User captures Samsung price and adds to cart
    And User navigates to shopping cart
    Then Both products should be in cart
    And Prices should be compared and printed
    When Higher priced product is removed from cart
    Then Remaining product details should be displayed in console
    And Only lower priced product should remain in cart
