@OrangeHRM
Feature: OrangeHRM Login and Admin Search

  @login
  Scenario: Successful login with valid credentials
    Given the user is on the OrangeHRM login page
    When the user enters valid username and password
    And clicks the login button
    Then the user should be redirected to the dashboard

  @login
  Scenario: Login with empty username
    Given the user is on the OrangeHRM login page
    When the user leaves the username field empty and enters a valid password
    And clicks the login button
    Then a username required message should be displayed

  @login
  Scenario: Login with empty password
    Given the user is on the OrangeHRM login page
    When the user enters a valid username and leaves the password field empty
    And clicks the login button
    Then a password required message should be displayed

@admin
Scenario: Admin search for all Excel rows after login
  Given the user is on the OrangeHRM login page
  When the user enters valid username and password
  And clicks the login button
  And navigates to the Admin tab
  Then the user performs admin search for all Excel rows

@pim
Scenario: Add and search employee in PIM
  Given the user is on the OrangeHRM login page
  When the user enters valid username and password
  And clicks the login button
  And navigates to the PIM tab
  And clicks the Add button
  And enters valid employee details and saves the record
  Then the user should be able to search and find the employee in the records
  

