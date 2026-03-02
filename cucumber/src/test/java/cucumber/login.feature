Feature: Validating the Login page

  Scenario: Validate the valid username and password
    Given Login to URL "https://adactinhotelapp.com/"
    When Enter the username "Yuvaraj"
    And Enter the passwrod "12345"
    And click the log in button
    Then Validate the Home page
