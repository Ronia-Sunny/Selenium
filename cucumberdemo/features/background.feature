@smoketest

Feature: Register new user

Background: User reaches the registration page

Scenario: Register with valid details
When I enter the valid register details
Then my account has been registered

Scenario: Register with invalid details
When I enter the invalid register details 
Then the system generates an error message 
 