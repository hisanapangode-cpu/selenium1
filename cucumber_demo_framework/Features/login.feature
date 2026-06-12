Feature: login feature
  verify if user is able to login to the site
  Scenario: login as authenticated user
    Given user is on the homepage
    When user enter username and password
    Then user assert the title