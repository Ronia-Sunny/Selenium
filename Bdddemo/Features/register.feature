Feature:Registering new user
Scenario: Registering with valid value
Given the user wants to register
When he enters the username as "admin" and password as "admin"
Then he reaches the welcome page