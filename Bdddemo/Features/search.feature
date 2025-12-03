@search

Feature: Search the feature
Scenario: Search valid product
Given the user in the home page for searching valid products
When he enter the valid product details and submits
Then the user in the login page

Scenario: Search invalid product
Given the user in the home page for searching invalid products
When he enter the invalid product details and submits
Then the user in the invalid page
