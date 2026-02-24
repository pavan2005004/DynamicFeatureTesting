Feature: Dynamic Properties Testing

  Scenario: Verify dynamic elements on page
    Given user opens dynamic properties page
    When user waits for button to be enabled and clicks
    And user waits for button to appear and clicks
    Then user verifies color change button