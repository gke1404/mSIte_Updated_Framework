Feature: Verify the My Order Module in the Application

  Background:
    Given user clicks on the Account
    When user clicks on the Login button
    And user enters the mobile number
    And user clicks on the Continue button
    Then user enters the OTP
    And user clicks on the Account button
    And user validates that login successfully
    And user clicks on the Account button

  @regression
  Scenario: Validate navigation of the “My Orders” page
    Given user clicks on the Account button
    When user clicks on the My Orders button
    Then user validates that My Orders page navigation

  @regression
  Scenario: Validate navigation of the “In-Store" option
    Given user clicks on the Account button
    When user clicks on the My Orders button
    Then user validates that My Orders page navigation
    And user clicks on the in store option
    And user validates that product list is displays

  @regression
  Scenario: Verify the functionality of Get Shopping button
    Given user clicks on the Account button
    When user clicks on the My Orders button
    Then user validates that My Orders page navigation
    And user clicks on the in store option
    And user clicks on the Get Shopping button