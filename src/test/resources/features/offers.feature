Feature: Verify the Offers Module in the Application

  Background:
    Given user clicks on the Account
    When user clicks on the Login button
    And user enters the mobile number
    And user clicks on the Continue button
    Then user enters the OTP
    And user clicks on the Account button
    And user validates that login successfully
    And user clicks on the Offers button

  @regression
  Scenario: Verify the Offer Page Navigation
    When user validates that offers page navigation

  @regression
  Scenario: Verify the Exclusive Offers banner
    When user clicks on the exclusive offers banner

  @regression
  Scenario: Verify the Everything on Falt discounts banners
    When user clicks on the first banner
    And user clicks the Sort option
    And user selects the Price Low to High option
    And user validates that the Low to High sort option is applied

  @regression
  Scenario: Verify the Everything on Falt discounts banners
    When user clicks on the second banner
    Then user clicks the Sort option
    And user selects the Price High to Low option
    And user validates that the High to Low sort option is applied

  @regression
  Scenario: Verify the Everything on Falt discounts banners
    When user clicks on the third banner
    And user clicks the Filter option
    Then user selects the sub categories filter
    And user clicks on the Apply button
    And user validates that filter applied or not

  @regression
  Scenario: Verify the Everything on Falt discounts banners
    When user clicks on the fourth banner
    And user clicks the Filter option
    Then user selects the sub categories filter
    And user clicks on the Apply button
    And user validates that filter applied or not

  @regression
  Scenario: Verify the Everything on Falt discounts banners
    When user clicks on the fifth banner
    Then user clicks the Sort option
    And user selects the Price High to Low option
    And user validates that the High to Low sort option is applied

  @regression
  Scenario: Verify the Everything on Falt discounts banners
    When user clicks on the sixth banner
    Then user clicks the Sort option
    And user selects the Price High to Low option
    And user validates that the High to Low sort option is applied

  @regression
  Scenario: Verify the The Budget Store banners
    When user clicks on the first banner from Budget store
    And user clicks the Sort option
    And user selects the Price Low to High option
    And user validates that the Low to High sort option is applied

  @regression
  Scenario: Verify the The Budget Store banners
    When user clicks on the second banner from Budget store
    And user clicks the Sort option
    And user selects the Price Low to High option
    And user validates that the Low to High sort option is applied

  @regression
  Scenario: Verify the The Budget Store banners
    When user clicks on the third banner from Budget store
    Then user clicks the Sort option
    And user selects the Price High to Low option
    And user validates that the High to Low sort option is applied

  @regression
  Scenario: Verify the The Budget Store banners
    When user clicks on the fourth banner from Budget store
    Then user clicks the Sort option
    And user selects the Price High to Low option
    And user validates that the High to Low sort option is applied

  @regression
  Scenario: Verify the The Budget Store banners
    When user clicks on the fifth banner from Budget store
    Then user clicks the Sort option
    And user selects the Price High to Low option
    And user validates that the High to Low sort option is applied

  @regression
  Scenario: Verify the The Budget Store banners
    When user clicks on the sixth banner from Budget store
    Then user clicks the Sort option
    And user selects the Price High to Low option
    And user validates that the High to Low sort option is applied

  @regression
  Scenario: Verify the The Budget Store banners
    When user clicks on the seventh banner from Budget store
    Then user clicks the Sort option
    And user selects the Price High to Low option
    And user validates that the High to Low sort option is applied

  @regression
  Scenario: Verify the The Budget Store banners
    When user clicks on the eighth banner from Budget store
    Then user clicks the Sort option
    And user selects the Price High to Low option
    And user validates that the High to Low sort option is applied

  @regression
  Scenario: Verify the The Budget Store banners
    When user clicks on the ninth banner from Budget store
    Then user clicks the Sort option
    And user selects the Price High to Low option
    And user validates that the High to Low sort option is applied
