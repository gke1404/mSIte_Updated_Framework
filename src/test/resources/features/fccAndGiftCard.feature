Feature: Verify the FCC and Gift Card feature in the Application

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
  Scenario: TES4815 - Ensure First Connect membership navigation
    When user clicks on the FCC strip in the Account page
    And user validates that FCC page navigation successfully

  @regression
  Scenario: Verify the First Connect membership option opens the membership benefits
    When user clicks on the FCC strip in the Account page
    And user validates that FCC page navigation successfully
    And user selects the silver edge
    And user validates that silver edge benefits
    And user selects the Golden glow
    Then user validates that Golden glow benefits
    And user selects the Platinum Aura
    And user validates that Platinum Aura benefits

  @regression
  Scenario: Validate navigation of the “Gift Card/EGV” page from quick action
    Given user clicks on the Account button
    When user clicks on the Gift Card button
    Then user validates that Gift card page navigation

  @regression
  Scenario: Verify the Gift Card to bag
    Given user clicks on the Account button
    When user clicks on the Gift Card button
    Then user validates that Gift card page navigation
    And user selects the gift card product
    And user clicks on the Add to Bag
    And user enters the first name for Gift
    And user enters the last name for Gift
    And user enters the Email
    And user enters the Confirm Email
    And user clicks on the Proceed button
    And user validates that error message is displayed if there are other products in your cart

  @regression
  Scenario: Validate navigation of the “Gift Card/EGV” page from account page
    Given user clicks on the Account button
    When user clicks on the Gift Card option
    Then user validates that Gift card page navigation