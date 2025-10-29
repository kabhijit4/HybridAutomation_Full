Feature: Create User API
  Scenario: Create a user
    Given I create user with name "morpheus" and job "leader"
    Then status code should be 201
