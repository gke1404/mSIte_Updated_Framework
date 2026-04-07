@act
Feature: User Login Functionality with Valid and Invalid Data

  @regression
  Scenario: TES4411 - Verify the sign-in functionality via phone number for an existing user
    When user clicks on the Login button
    And user enters the mobile number
    And user clicks on the Continue button
    Then user enters the OTP
    And user clicks on the Account button
    And user validates that login successfully

  @regression
  Scenario: TES3891 - Verify the Logout Button
    Given user clicks on the Account
    When user clicks on the Login button
    And user enters the mobile number
    And user clicks on the Continue button
    Then user enters the OTP
    And user clicks on the Account button
    And user validates that login successfully
    And user clicks on the Logout button
    And user clicks on the Yes Logout button

  @regression
  Scenario: TES4413 - Verify the Incorrect OTP functionality
    When user clicks on the Login button
    And user enters a different mobile number
    And user clicks on the Continue button
    Then user enters the Invalid OTP
    And user validates that Invalid OTP message is displayed

  @regression
  Scenario: TES4414 - Verify the Resend OTP functionality
    When user clicks on the Login button
    And user enters a different mobile number
    And user clicks on the Continue button
    Then user enters the Invalid OTP
    And user validates that Invalid OTP message is displayed
    And user clicks on the Resend OTP option
    And user validates that Resend OTP send successfully