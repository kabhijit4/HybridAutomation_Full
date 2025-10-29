Feature: Login Feature
  @UI
  Scenario: Valid login
    Given User opens app
    When User logs in with valid credentials
    Then User should see products list

  @UI
  Scenario: Invalid login
    Given User opens app
    When User logs in with invalid credentials
    Then Error message is shown
