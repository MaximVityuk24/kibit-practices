Feature: Account API testing

  Scenario: Create an account
    Given a valid account payload
    When a POST request is sent to create an account
    Then the account is successfully created with status code 201 and message "Account created successfully"
