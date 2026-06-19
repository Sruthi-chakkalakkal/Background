Feature: Login Functionality

Background:
Given User opens browser
And User navigates to login page

Scenario: Valid Login

When User enters valid username
And User enters valid password
And User clicks login button
Then Login should be successful

Scenario: Verify Logo

Then Logo should be displayed