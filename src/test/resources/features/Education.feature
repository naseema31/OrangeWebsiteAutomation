Feature: OrangeHRM Education Functionality
  Background:
    Given user logs into OrangeHRM application with username "Admin" and password "admin123"

  @education
  Scenario: Add new education level
    When user clicks on Admin menu
    And user opens Qualifications menu
    And user clicks on Education option
    And user clicks on Education Add button
    And user enters education level dynamically
    And user clicks on Education Save button
    Then education level should be added successfully