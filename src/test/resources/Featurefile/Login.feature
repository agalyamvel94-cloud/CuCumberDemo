Feature: Login functionality

  Scenario: User logs into Facebook with invalid credentials
    Given User need to open the chrome browser
    When user enters invalid username
    And user enters invalid password
    And user clicks the login button
    Then user should go to error page 