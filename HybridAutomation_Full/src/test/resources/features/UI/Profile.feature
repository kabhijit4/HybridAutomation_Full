Feature: Profile Feature
  @UI
  Scenario: Basic Profile scenario
    Given User opens app
    When User logs in with valid credentials
    Then User should see products list
