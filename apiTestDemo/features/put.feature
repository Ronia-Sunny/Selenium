Feature: Testing PUT request
Scenario: Testing the API
Given the user is in the URL https://jsonplaceholder.typicode.com/posts
When he sends PUT request
Then he recieves a status code of 200