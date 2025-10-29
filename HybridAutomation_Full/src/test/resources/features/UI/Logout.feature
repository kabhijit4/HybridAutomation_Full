Feature: Logout Feature
  @UI
  Scenario: Basic Logout scenario
    Given User opens app
    When User logs in with valid credentials
    Then User should see products list
