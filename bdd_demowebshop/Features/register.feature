Feature: Registering users
Scenario Outline: Testing registration feature
Given the user is in registration page
When he enters valid <gender> and valid <firstname> and valid <lastname> and valid <email>
Then the system navigates to home page of the user
