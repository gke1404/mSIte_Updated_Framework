Feature: Verify the Wishlist Module in the Application

  Background:
    Given user clicks on the Account
    When user clicks on the Login button
    And user enters the mobile number
    And user clicks on the Continue button
    Then user enters the OTP
    And user clicks on the Account button
    And user validates that login successfully

  @regression
  Scenario: Validate navigation of the “Wishlist” page
    Given user clicks on the Account button
    When user clicks on the Wishlist button
    Then user validates that wishlist page navigation

  @regression
  Scenario: Validate navigation of the “Wishlist” page from Home Page
    Given user clicks on the Home button
    When user clicks on the wishlist icon from home page
    Then user validates that wishlist page navigation

  @regression
  Scenario: Verify the Add Product to Cart from Wishlist
    Given user clicks on the Account button
    When user clicks on the Wishlist button
    Then user validates that wishlist page navigation
    And user clicks on the move to bag button
    And user selects the size
    And user clicks on the move th Bag
    And user validates that product add to bag

  @regression
  Scenario: Verify the Back to Top Button from Wishlist Page
    Given user clicks on the Account button
    When user clicks on the Wishlist button
    Then user validates that wishlist page navigation
    Then user scrolls down for three times
    And user clicks on the back to top array

  @regression
  Scenario: Verify the Product Details Page navigation from Wishlist Page
    Given user clicks on the Account button
    When user clicks on the Wishlist button
    Then user validates that wishlist page navigation
    And user selects the product

  @regression
  Scenario: Verify the Remove Product from Wishlist
    Given user clicks on the Account button
    When user clicks on the Wishlist button
    Then user validates that wishlist page navigation
    And user clicks on the remove mark
    And user clicks on the Remove Item
    And user validates that product removed from wishlist Page

  @regression
  Scenario: Verify the Adding Product to Wishlist from Product Details Page
    Given user clicks on the Home button
    When user selects the Men category
    And user selects the sub category from the men category
    Then user selects the product
    And user clicks on the wishlist icon from the PDP
    And user validates that product is added to wishlist