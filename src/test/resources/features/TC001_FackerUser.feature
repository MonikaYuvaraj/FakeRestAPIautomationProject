Feature: Create and validate a user in FakeREST API
  
  Scenario: Create a user and validate response
    Given User creates a user with id 0 , name "string" and password "string"
    Then User should get status code 200
    And Response should contain username "string"