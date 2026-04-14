Feature: Verify the Guest User in the Application

  Background:
    Given user clicks on the Get Started button
    When user clicks on the Home button

  @regression
  Scenario: Validate navigation of the “Wishlist” page
    Given user clicks on the Account button
    When user clicks on the Wishlist button
    Then user should see the login pop up for sign in

  @regression
  Scenario: Validate navigation of the “My Orders” page
    Given user clicks on the Account button
    When user clicks on the My Orders button
    Then user should see the login pop up for sign in

  @regression
  Scenario: Validate navigation of the “Gift Card/EGV” page from quick action
    Given user clicks on the Account button
    When user clicks on the Gift Card button
    Then user should see the login pop up for sign in

  @regression
  Scenario: Verify the Guest User “Wishlist” page
    When user clicks on the wishlist icon from home page
    Then user should see the login pop up for sign in

  @regression
  Scenario: Verify the Guest User “Cart” page
    When user clicks on the Cart button
    And user validates that cart page navigation
    And user clicks on the Place Order button
    Then user should see the login pop up for sign in
    Then user should see the login pop up for sign in

  @regression
  Scenario: Verify the functionality of Place Order button for Guest User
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
    Then user should see the login pop up for sign in

  @regression
  Scenario: Verify the Adding Product to Wishlist from Product Details Page
    Given user clicks on the Home button
    When user selects the Men category
    And user selects the sub category from the men category
    Then user selects the product
    And user clicks on the wishlist icon from the PDP
    Then user should see the login pop up for sign in

  @regression
  Scenario: Verify the Sort functionality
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
  Scenario: Verify the Product Details Page navigation
    When user selects the Men category
    And user selects the sub category from the men category
    Then user selects the product
    And user validates that product is navigated to the PDP

  @regression
  Scenario: Verify the Similar Product widget
    When user selects the Men category
    And user selects the sub category from the men category
    Then user selects the product
    And user validates that similar products widget is display or not

  @regression
  Scenario: Verify the Recommended for You Product widget
    When user selects the Men category
    And user selects the sub category from the men category
    Then user selects the product
    And user validates that recommended for you products widget is display or not

  @regression
  Scenario: Verify the Valid Pin Code check without selecting the Size variant
    When user selects the Men category
    And user selects the sub category from the men category
    Then user selects the product
    And user enters the valid pin code to check
    And user clicks on the check option
    And user validates that appreciate error message is displayed

  @regression
  Scenario: Verify the Invalid Pin Code check
    When user selects the Men category
    And user selects the sub category from the men category
    Then user selects the product
    And user enters the Invalid pin code to check
    And user clicks on the check option
    And user validates that appreciate invalid error message is displayed

  @regression
  Scenario: Verify the Offers Details Displays
    When user selects the Men category
    And user selects the sub category from the men category
    Then user selects the product
    And user validates that available offer

  @regression
  Scenario: Verify the View Price Details in Address Page for Guest User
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
    And user clicks on the view details
    And user validates that price details is displaying

  @regression
  Scenario: Verify the Casual Men Wear Category
    When user clicks on the Men category
    And user expand the Casual Wear
    And user clicks on the show all
    Then user validates that casual wear page navigated

  @regression
  Scenario: Verify the Western Women Category
    When user clicks on the Women category
    And user expand the Western Wear
    And user clicks on the show all
    Then user validates that Western Wear page navigated

  @regression
  Scenario: Verify the Boys Kids Category
    When user clicks on the Kids category
    And user expand the Boys
    And user clicks on the show all
    Then user validates that Boys page navigated

  @regression
  Scenario: Verify the Guest user Luxe Page Navigation
    When user clicks on the Luxe button
    Then user validates that Luxe page navigation after login

  @regression
  Scenario: Verify the Offer Page Navigation
    When user clicks on the Offers button
    Then user validates that offers page navigation

  @regression
  Scenario: Verify the Everything on Falt discounts banners
    When user clicks on the first banner
    And user clicks the Sort option
    And user selects the Price Low to High option
    And user validates that the Low to High sort option is applied

  @regression
  Scenario: Verify the The Budget Store banners
    When user clicks on the first banner from Budget store
    And user clicks the Sort option
    And user selects the Price Low to High option
    And user validates that the Low to High sort option is applied

  @regression
  Scenario: Validate navigation of the “Wishlist” page from Luxe page
    When user clicks on the wishlist icon from home page
    Then user should see the login pop up for sign in

  @regression
  Scenario: Validate navigation of the “Cart” page from Luxe Page
    When user clicks on the Cart button
    And user validates that cart page navigation
    And user clicks on the Place Order button
    Then user should see the login pop up for sign in
