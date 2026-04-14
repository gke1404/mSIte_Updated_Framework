Feature: Verify the Discover Module in the Application

  Background:
    Given user clicks on the Account
    When user clicks on the Login button
    And user enters the mobile number
    And user clicks on the Continue button
    Then user enters the OTP
    And user clicks on the Account button
    And user validates that login successfully
    And user clicks on the Discover button

  @regression
  Scenario: Verify the Discover Navigation
    Then user validates that discover page navigation

  @regression
  Scenario: Verify the Casual Men Wear Category
    When user clicks on the Men category
    And user expand the Casual Wear
    And user clicks on the show all
    Then user validates that casual wear page navigated

  @regression
  Scenario: Verify the India & Festive Men Wear Category
    When user clicks on the Men category
    And user expand the Indian and Festive Wear
    And user clicks on the show all
    Then user validates that Indian and festive Wear page navigated

  @regression
  Scenario: Verify the Formal Men Wear Category
    When user clicks on the Men category
    And user expand the Formal
    And user clicks on the show all
    Then user validates that Formal  Wear page navigated

  @regression
  Scenario: Verify the Western Women Category
    When user clicks on the Women category
    And user expand the Western Wear
    And user clicks on the show all
    Then user validates that Western Wear page navigated

  @regression
  Scenario: Verify the Winter Women Wear Category
    When user clicks on the Women category
    And user expand the Winter Wear
    And user clicks on the show all
    Then user validates that Winter page navigated

  @regression
  Scenario: Verify the Athleisure Women Wear Category
    When user clicks on the Women category
    And user expand the Athleisure Wear
    And user clicks on the show all
    Then user validates that Athleisure page navigated

  @regression
  Scenario: Verify the Girls Kids Category
    When user clicks on the Kids category
    And user expand the Girls
    And user clicks on the show all
    Then user validates that Girls page navigated

  @regression
  Scenario: Verify the Boys Kids Category
    When user clicks on the Kids category
    And user expand the Boys
    And user clicks on the show all
    Then user validates that Boys page navigated

  @regression
  Scenario: Verify the Kids Accessories Category
    When user clicks on the Kids category
    And user expand the Kids Accessories
    And user clicks on the show all
    Then user validates that Kids Accessories page navigated

  @regression
  Scenario: Verify the Makeup Beauty Category
    When user clicks on the Beauty category
    And user expand the Makeup
    And user clicks on the show all
    Then user validates that Makeup page navigated

  @regression
  Scenario: Verify the Skin Beauty Category
    When user clicks on the Beauty category
    And user expand the Skin
    And user clicks on the show all
    Then user validates that Skin page navigated

  @regression
  Scenario: Verify the Hair Beauty Category
    When user clicks on the Beauty category
    And user expand the Hair
    And user clicks on the show all
    Then user validates that Hair page navigated

  @regression
  Scenario: Verify the Mens Watches Category
    When user clicks on the Watches category
    And user expand the Mens Watches
    And user clicks on the show all
    Then user validates that Mens watches page navigated

  @regression
  Scenario: Verify the Women's Watches Category
    When user clicks on the Watches category
    And user expand the Women Watches
    And user clicks on the show all
    Then user validates that Women watches page navigated

  @regression
  Scenario: Verify the Kids Watches Category
    When user clicks on the Watches category
    And user expand the Kids Watches
    And user clicks on the show all
    Then user validates that Kids watches page navigated

  @regression
  Scenario: Verify the Gifts for Her Category
    When user clicks on the Gifts category
    And user expand the Gifts For Her
    And user clicks on the show all
    Then user validates that gifts page navigated

  @regression
  Scenario: Verify the Gifts for Him Category
    When user clicks on the Gifts category
    And user expand the Gifts For Him
    And user clicks on the show all
    Then user validates that gifts page navigated

  @regression
  Scenario: Verify the House Warming Gift Category
    When user clicks on the Gifts category
    Then user expand the House Warming Gift
    And user clicks on the show all

  @regression
  Scenario: Verify the Bedding Home Category
    When user clicks on the Home category
    And user expand the Bedding
    And user clicks on the show all
    Then user validates that  page navigated

  @regression
  Scenario: Verify the Living Home Category
    When user clicks on the Home category
    And user expand the living
    And user clicks on the show all
    Then user validates that living page navigated
