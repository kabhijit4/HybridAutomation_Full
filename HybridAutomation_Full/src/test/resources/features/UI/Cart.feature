Feature: Cart Feature
  @UI
  Scenario: Basic Cart scenario
    Given User opens app
    When User logs in with valid credentials
    Then User should see products list
