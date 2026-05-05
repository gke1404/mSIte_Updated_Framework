Feature: User Login Functionality with Valid and Invalid Data

  @regression
  Scenario: TES4411 - Verify the sign-in functionality via phone number for an existing user
    Given user clicks on the Account
    When user clicks on the Login button
    And user enters the mobile number
    And user clicks on the Continue button
    Then user enters the OTP
    And user clicks on the Continue button
    And user validates that login successfully

  @regression
  Scenario: Verify the sign-in functionality via invalid phone number
    Given user clicks on the Account
    When user clicks on the Login button
    And user enters the invalid mobile number
    Then user validates that error message is displayed for invalid Number

  @regression
  Scenario: TES3891 - Verify the Logout Button
    Given user clicks on the Account
    When user clicks on the Login button
    And user enters the mobile number
    And user clicks on the Continue button
    Then user enters the OTP
    And user clicks on the Continue button
    And user validates that login successfully
    And user clicks on the Logout button
    And user clicks on the Yes Logout button

  @regression @act
  Scenario: TES4413 - Verify the Incorrect OTP functionality
    Given user clicks on the Account
    When user clicks on the Login button
    And user enters a different mobile number
    And user clicks on the Continue button
    Then user enters the Invalid OTP
    And user clicks on the Continue button
    And user validates that Invalid OTP message is displayed

  @regression
  Scenario: TES4414 - Verify the Resend OTP functionality
    Given user clicks on the Account
    When user clicks on the Login button
    And user enters a different mobile number
    And user clicks on the Continue button
    Then user enters the Invalid OTP
    And user clicks on the Continue button for Android
    And user validates that Invalid OTP message is displayed
    And user clicks on the Resend OTP option
    And user validates that Resend OTP send successfully