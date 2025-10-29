Feature: Search Feature
  @UI
  Scenario: Basic Search scenario
    Given User opens app
    When User logs in with valid credentials
    Then User should see products list
