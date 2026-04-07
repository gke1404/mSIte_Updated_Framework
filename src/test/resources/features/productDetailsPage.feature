Feature: Verify the Product Details Page in the Application

  Background:
    When user clicks on the Login button
    And user enters the mobile number
    And user clicks on the Continue button
    Then user enters the OTP
    And user clicks on the Account button
    And user validates that login successfully
    And user clicks on the Home button

  @regression
  Scenario: Verify the Product Details Page navigation
    When user selects the Men category
    And user selects the sub category from the men category
    Then user selects the product
    And user validates that product is navigated to the PDP

  @regression
  Scenario: Verify the Offers functionality
    When user selects the Men category
    And user selects the sub category from the men category
    Then user selects the product
    And user clicks on the view all option
    And user validates that available offer list

  @regression
  Scenario: Verify the Offers functionality
    When user selects the Men category
    And user selects the sub category from the men category
    Then user selects the product
    And user validates that product highlights details

  @regression
  Scenario: Verify the Similar Product widget
    When user selects the Men category
    And user selects the sub category from the men category
    Then user selects the product
    And user validates that similar products widget is display or not

  @regression
  Scenario: Verify the Recommended for You Product widget
    When user selects the Men category
    And user selects the sub category from the men category
    Then user selects the product
    And user validates that recommended for you products widget is display or not

  @regression
  Scenario: Verify the Valid Pin Code check without selecting the Size variant
    When user selects the Men category
    And user selects the sub category from the men category
    Then user selects the product
    And user enters the valid pin code to check
    And user clicks on the check option
    And user validates that appreciate error message is displayed

  @regression
  Scenario: Verify the Invalid Pin Code check
    When user selects the Men category
    And user selects the sub category from the men category
    Then user selects the product
    And user enters the Invalid pin code to check
    And user clicks on the check option
    And user validates that appreciate invalid error message is displayed
