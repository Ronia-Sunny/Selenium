Feature: Sample API tests
Scenario: Test a sample PuT API
Given url 'https://jsonplaceholder.typicode.com/posts/1'
When method PUT
Then status 200
