Feature: Users API
  Scenario: List users
    Given I list users
    Then status code should be 200

  Scenario: Get single user
    Given I get single user with id 2
    Then status code should be 200
