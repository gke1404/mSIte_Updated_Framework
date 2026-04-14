Feature: Verify the Cart Module in the Application

  Background:
    Given user clicks on the Account
    When user clicks on the Login button
    And user enters the mobile number
    And user clicks on the Continue button
    Then user enters the OTP
    And user clicks on the Account button
    And user validates that login successfully
    And user clicks on the Home button

  @regression
  Scenario: Validate navigation of the “Cart” page from Home
    When user clicks on the Cart button
    Then user validates that cart page navigation

  @regression
  Scenario: Verify the Adding Product to Cart
    When user selects the Men category
    And user selects the sub category from the men category
    Then user selects the product
    And user clicks on the Add to Bag
    And user selects the size
    And user clicks on the Add to Bag
    And user validates that product add to bag

  @regression
  Scenario: Verify the Removing Product from Cart
    When user selects the Men category
    And user selects the sub category from the men category
    Then user selects the product
    And user clicks on the Add to Bag
    And user selects the size
    And user clicks on the Add to Bag
    And user validates that product add to bag
    And user clicks on the Go to Bag button
    And user validates that cart page navigation
    And user clicks on the Remove mark to remove the product form cart
    And user clicks on the Remove Button
    And user validates that product removed from the cart page

  @regression
  Scenario: Verify the Move Product to Wishlist from Cart
    When user selects the Men category
    And user selects the sub category from the men category
    Then user selects the product
    And user clicks on the Add to Bag
    And user selects the size
    And user clicks on the Add to Bag
    And user validates that product add to bag
    And user clicks on the Go to Bag button
    And user validates that cart page navigation
    And user clicks on the Remove mark to remove the product form cart
    And user clicks on the Move To Wishlist button
    And user validates that product moved to wishlist from cart

  @regression
  Scenario: Verify the Invalid Coupons
    When user selects the Men category
    And user selects the sub category from the men category
    Then user selects the product
    And user clicks on the Add to Bag
    And user selects the size
    And user clicks on the Add to Bag
    And user validates that product add to bag
    And user clicks on the Go to Bag button
    And user validates that cart page navigation
    And user clicks on the All coupons options
    And user validates tha coupons popup id displayed
    And user applies first coupons in the list
    And user validates that invalid coupon code message is displayed

  @regression
  Scenario: Verify the Price Details is displayed
    When user selects the Men category
    And user selects the sub category from the men category
    Then user selects the product
    And user clicks on the Add to Bag
    And user selects the size
    And user clicks on the Add to Bag
    And user validates that product add to bag
    And user clicks on the Go to Bag button
    And user validates that cart page navigation
    And user validates price details is displaying

  @regression
  Scenario: Verify the View Price Details in Cart Page
    When user selects the Men category
    And user selects the sub category from the men category
    Then user selects the product
    And user clicks on the Add to Bag
    And user selects the size
    And user clicks on the Add to Bag
    And user validates that product add to bag
    And user clicks on the Go to Bag button
    And user validates that cart page navigation
    And user clicks on the view details
    And user validates that price details is displaying