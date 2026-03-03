Feature: User Login Function
This feature is to implement user login functionality

Scenario Outline: Valid Login
Given User is on login page
When User enters "<username>" and "<password>" 
Then Should display list page

Examples:
 | username | password |
 | standard_user | secret_sauce |
 | visual_user | secret_sauce |
 

Scenario: InValid Login
Given User is on login page
When User enters "standard_user1" and "secret_sauce1"
Then Should display error message 