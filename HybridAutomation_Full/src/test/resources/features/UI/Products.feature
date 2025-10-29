Feature: Products
  @UI
  Scenario: Add to cart
    Given User opens app
    When User logs in with valid credentials
    When User adds first product to cart
    Then Cart contains item
