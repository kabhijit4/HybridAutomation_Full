Feature: ProductDetails Feature
  @UI
  Scenario: Basic ProductDetails scenario
    Given User opens app
    When User logs in with valid credentials
    Then User should see products list
