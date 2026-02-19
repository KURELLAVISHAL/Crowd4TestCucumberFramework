Feature: verify login functionality
  Scenario: verify login with valid credentials
    Given user is on crowd4Test application
    When user clicks on login button in the header
    Then user enters username and password
    And user clicks on login button
