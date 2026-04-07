  Feature: Verify the Account Module in the Application

  Background:
    When user clicks on the Login button
    And user enters the mobile number
    And user clicks on the Continue button
    Then user enters the OTP
    And user clicks on the Account button
    And user validates that login successfully
    And user clicks on the Account button

  @regression
  Scenario: TES4806 - Validate navigation of the “My Account” page
    Then user validates that my account page navigation

  @regression
  Scenario: TES4808 - Verify My Profile navigation
    When user clicks on the My Profile
    Then user validates that My Profile Navigation

  @regression
  Scenario: TES4809 - Verify the functionality of editing profile details
    When user clicks on the My Profile
    And user validates that My Profile Navigation
    And user enters the first name
    And user enters the last name
    Then user selects the gender

  @regression
  Scenario: TES4810 - Verify the functionality of adding a new address
    When user clicks on the Manage Address
    And user clicks on the Add Address button
    And user enters the first name
    And user enters the last name
    And user enters the mobile number for new address
    And user enters the Pin code
    And user enter the Address
    Then user select the save address as work
    And user clicks on the Add Address to save

  @regression
  Scenario: TES4811 - Verify the functionality of editing an existing address
    When user clicks on the Manage Address
    And user clicks on the edit button
    And user enters the first name
    And user enters the last name
    And user enters the mobile number for new address
    And user enters the Pin code
    And user enter the Address
    Then user select the save address as work
    And user clicks on the Save changes

  @regression
  Scenario: TES4812 - Verify the functionality of deleting an address
    When user clicks on the Manage Address
    And user clicks on the Remove button
    Then user clicks on the Confirmed Remove button
    And user validates that address delect successfully

  @regression
  Scenario: TES4815 - Ensure First Connect membership option opens the membership details page
    When user clicks on the FCC strip in the Account page
    Then user validates that FCC page navigation successfully

  @regression
  Scenario: TES4428 - Verify the functionality of adding a address with invalid pin code or phone
    When user clicks on the Manage Address
    And user clicks on the Add Address button
    And user enters the first name
    And user enters the last name
    And user enters the Invalid mobile number
    And user enters the Invalid Pin code
    And user validates that error message is displayed
