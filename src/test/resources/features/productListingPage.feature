Feature: Verify the Product Listing Page in the Application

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
  Scenario: TES4806 - Verify the Sort functionality
    And user selects the Men category
    When user selects the sub category from the men category
    And user clicks the Sort option
    And user selects the Price Low to High option
    And user validates that the Low to High sort option is applied
    Then user clicks the Sort option
    And user selects the Price High to Low option
    And user validates that the High to Low sort option is applied

  @regression
  Scenario: Verify the Single Filter functionality
    And user selects the Men category
    When user selects the sub category from the men category
    And user clicks the Filter option
    Then user selects the sub categories filter
    And user clicks on the Apply button
    And user validates that filter applied or not

  @regression
  Scenario: Verify the Multiple Filter functionality
    And user selects the Men category
    When user selects the sub category from the men category
    And user clicks the Filter option
    Then user selects the sub categories filter
    And user clicks on the Apply button
    And user clicks the Filter option
    And user selects the Brands
    And user clicks on the Apply button
    And user clicks the Filter option
    And user selects the Size
    And user clicks on the Apply button
    And user validates that filter applied or not

  @regression
  Scenario: Verify the both combine Sort and Filter functionality
    And user selects the Men category
    When user selects the sub category from the men category
    And user clicks the Sort option
    And user selects the Price Low to High option
    And user validates that the Low to High sort option is applied
    And user clicks the Filter option
    Then user selects the sub categories filter
    And user clicks on the Apply button
    And user clicks the Filter option
    And user selects the Brands
    And user clicks on the Apply button
    And user validates that filter applied or not

  @regression
  Scenario: Verify the Adding the Product to wishlist from Product Listing Page
    When user selects the Men category
    And user selects the sub category from the men category
    Then user clicks on the wishlist icon to add product to wishlist
    And user validates that product is added to wishlist

  @regression
  Scenario: Verify the Removing the Product to wishlist from Product Listing Page
    When user selects the Men category
    And user selects the sub category from the men category
    Then user clicks on the wishlist icon to remove product to wishlist
    And user validates that product is removed from wishlist

  @regression
  Scenario: Verify the Product Details Page navigation from Product Listing Page
    When user selects the Men category
    And user selects the sub category from the men category
    Then user selects the product
    And user validates that product is navigated to the PDP

  @regression
  Scenario: Verify the Similar Products navigation from Product Listing Page
    When user selects the Men category
    And user selects the sub category from the men category
    Then user clicks on the similar product icon from the PLP
    And user validates that similar products are displayed

  @regression
  Scenario: Verify the Back to Top Button from Product Listing Page
    When user selects the Men category
    And user selects the sub category from the men category
    Then user scrolls down for three times
    And user clicks on the back to top array