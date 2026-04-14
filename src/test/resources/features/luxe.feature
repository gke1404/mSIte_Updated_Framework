Feature: Verify the Luxe Module in the Application

  Background:
    Given user clicks on the Account
    When user clicks on the Login button
    And user enters the mobile number
    And user clicks on the Continue button
    Then user enters the OTP
    And user clicks on the Account button
    And user validates that login successfully
    And user clicks on the Luxe button

  @regression
  Scenario: Verify the Luxe Page Navigation
    Then user validates that Luxe page navigation after login

  @regression
  Scenario: Verify the Luxe Page All Option
    When user clicks on the All option
    Then user validates that Luxe page navigation

  @regression
  Scenario: Verify the Luxe Page Men Option
    When user clicks on the Men option
    Then user validates that Luxe page navigation

  @regression
  Scenario: Verify the Luxe Page Women Option
    When user clicks on the Women option
    Then user validates that Luxe page navigation

  @regression
  Scenario: Verify the Luxe Page Sun Glasses Option
    When user clicks on the Sun Glasses option
    Then user validates that Luxe page navigation

  @regression
  Scenario: Verify the Luxe Page Fragrance banners
    When user clicks on the Fragrance banner
    Then user validates that fragrance page navigation

  @regression
  Scenario: Verify the Luxe Page Watches banners
    When user clicks on the Watches banner
    Then user validates that watches page navigation

  @regression
  Scenario: Verify the New Arrival Banner
    When user clicks on the New Arrival gant Banner
    Then user validates that gant banner navigation

  @regression
  Scenario: Verify the New Arrival Banner
    When user clicks on the New Arrival Forever New Banner
    Then user validates that Forever new banner navigation

  @regression
  Scenario: Verify the Explore All option
    When user clicks on the explore all option

  @regression
  Scenario: Validate navigation of the “Wishlist” page from Luxe page
    When user clicks on the wishlist icon from home page
    Then user validates that wishlist page navigation

  @regression
  Scenario: Validate navigation of the “Cart” page from Luxe Page
    When user clicks on the Cart button
    Then user validates that cart page navigation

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
