Feature: Login functionality
  
  Scenario: Login with valid value
    Given the user is on the login page
    When he enters valid username "testingtest@user.com" and valid password "pass123"
    Then he should be logged in successfully
    And he reaches the home page
  
  Scenario: Login with invalid value
    Given the user is on the login page
    When he enters invalid username "invalid@example.com" and invalid password "Wrong@123"
    Then he should see an error message
    And he should remain on the login page