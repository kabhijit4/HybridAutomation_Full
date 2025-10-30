Feature: Data Driven Login Tests

  Scenario Outline: Valid and invalid login attempts
    Given the user is on the login page
    When the user enters username "<username>" and password "<password>"
    Then the login should be "<result>"

    Examples:
      | username | password | result   |
      | user1    | pass1    | success  |
      | user2    | wrong    | failure  |
      | admin    | admin123 | success  |

  Scenario: Multiple login attempts with data table
    Given the user is on the login page
    When the user tries to login with following credentials:
      | username | password |
      | user1    | pass1    |
      | user2    | wrong    |
      | admin    | admin123 |
    Then the login results should be displayed

  Scenario: Login attempts from external data source
    Given the user is on the login page
    When the user logs in using credentials from external source
    Then the login results should be validated
