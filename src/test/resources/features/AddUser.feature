Feature: OrangeHRM Add User Functionality
  Background:
    Given user logs into OrangeHRM application with username "Admin" and password "admin123"

  @adduser
  Scenario: Verify admin can add a new user
    When user clicks on Admin menu
    And user clicks on Add button
    And user selects user role as "Admin"
    And user enters employee name "Akshansh  Zaveri"
    And user enters dynamic username
    And user selects status as "Enabled"
    And user enters password "Password@123"
    And user clicks Save button
    Then user should see user created successfully