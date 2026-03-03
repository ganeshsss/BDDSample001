@PhaseTwo
Feature: TDasks CRUD Management

Background:User Login
Given User is logged in 

@SmokeTest
Scenario: Create a new contact
When User create a new contact

@RegressionTest
Scenario: View a Tasks
When User view contact details

Scenario: Delete a Contact
When User delete a contact