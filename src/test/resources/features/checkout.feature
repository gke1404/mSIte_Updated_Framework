Feature: Verify the Checkout Module in the Application

  Background:
    When user clicks on the Login button
    And user enters the mobile number
    And user clicks on the Continue button
    Then user enters the OTP
    And user clicks on the Account button
    And user validates that login successfully

  @regression
  Scenario: Validate navigation of the “Address” page
    Given user clicks on the Home button
    When user selects the Men category
    And user selects the sub category from the men category
    Then user selects the product
    And user clicks on the Add to Bag
    And user selects the size
    And user clicks on the Add to Bag
    And user validates that product add to bag
    And user clicks on the Go to Bag button
    And user validates that cart page navigation
    And user clicks on the Place Order button
    And user validates that address page navigation

  @regression
  Scenario: Verify the functionality of adding a new address
    Given user clicks on the Home button
    When user selects the Men category
    And user selects the sub category from the men category
    And user selects the product
    And user clicks on the Add to Bag
    And user selects the size
    And user clicks on the Add to Bag
    And user validates that product add to bag
    Then user clicks on the Go to Bag button
    And user validates that cart page navigation
    And user clicks on the Place Order button
    And user validates that address page navigation
    And user clicks on the Change button
    And user clicks on the Add new address option
    And user enters the first name
    And user enters the last name
    And user enters the Pin code
    And user enter the Address
    And user clicks on the Add Address button
    Then user select the save address as work
    And user clicks on the Add Address to save