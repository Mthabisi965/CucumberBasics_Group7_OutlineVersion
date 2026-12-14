Feature:User Login

  Scenario Outline: Successful login
    Given User is on the login page
    When User enters an email "<email>"
    And User enters a password "<password>"
    And User clicks on the submit button
    Then User should be logged in successfully

    Examples:
      | email                    | password   |
      | Tatalo@example.com       | @12345678  |
      | admin@gmail.com          | @12345678  |
      | mabairenatasha@gmail.com | 12345678@  |
      | test@Me.com              | Test1234!! |
      | 5372pamella@gmail.com    | @76543210  |

  Scenario Outline: Failed login
    Given User is on the login page
    When User enters an email "<email>"
    And User enters a password "<password>"
    And User clicks on the submit button
    Then User should see an error "<message>"


    Examples:
      | email              | password | message                           |
      | Tatalo@example.com | @9876    | Invalid email or password         |
      |                    |          | Please enter both email and password |






