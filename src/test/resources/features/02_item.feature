Feature: Item Management feature

Scenario: Add an Item
Given User is on login page
And User enters credentials
   | username | password |
   | standard_user | secret_sauce |
When User add Item
   | itemname |
   |Sauce Labs Backpack |
Then Item should be added to cart


