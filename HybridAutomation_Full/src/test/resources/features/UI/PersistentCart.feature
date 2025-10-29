Feature: PersistentCart Feature
  @UI
  Scenario: Basic PersistentCart scenario
    Given User opens app
    When User logs in with valid credentials
    Then User should see products list
