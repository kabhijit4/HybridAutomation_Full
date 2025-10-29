Feature: Checkout Feature
  @UI
  Scenario: Basic Checkout scenario
    Given User opens app
    When User logs in with valid credentials
    Then User should see products list
