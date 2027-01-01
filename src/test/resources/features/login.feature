
Feature: Application validation

  @smoke
  Scenario: Verify application title
    Given the application is open
    When I check the application title
    Then the application title should be "Google"

  @regression
  Scenario: Verify application URL
    Given the application is open
    When I check the application URL
    Then the application URL should contain "google.com"

  @regression
  Scenario: Verify page refresh
    Given the application is open
    When I refresh the application
    When I check the application title
    Then the application title should be "Google"
