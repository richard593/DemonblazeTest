Feature: Connectivity test for Demoblaze API

  Scenario: Verify products endpoint responds with success
    Given url 'https://api.demoblaze.com/entries'
    When method get
    Then status 200