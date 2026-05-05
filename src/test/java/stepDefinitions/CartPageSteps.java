//package stepDefinitions;
//
//import context.TestContext;
//import io.cucumber.java.Scenario;
//import io.cucumber.java.en.And;
//import io.cucumber.java.en.Then;
//import io.cucumber.java.en.When;
//import org.testng.Assert;
//import pages.CartPage;
//import pages.ProductDetailsPage;
//
//public class CartPageSteps {
//
//    TestContext context;
//    Scenario scenario;
//    CartPage cartPage;
//    ProductDetailsPage pdp;
//
//    public CartPageSteps(TestContext context) {
//        this.context = context;
//        this.scenario = context.scenario;
//        this.cartPage = new CartPage(context.driver);
//        this.pdp =  new ProductDetailsPage(context.driver);
//    }
//
//    @When("user clicks on the Cart button")
//    public void userClicksOnTheCartButton() {
//        cartPage.clickCartButton();
//    }
//    @Then("user validates that cart page navigation")
//    public void userValidatesThatCartPageNavigation() {
//        String cartPageTitle = cartPage.getCartPageTitle();
//        Assert.assertTrue(cartPageTitle.contains("Bag"), "Cart page is not navigated");
//        scenario.log("Cart Page is Navigated");
//    }
//    @And("user clicks on the Add to Bag")
//    public void userClicksOnTheAddToBag() {
//        pdp.clickOnAddToBag();
//    }
//    @And("user clicks on the Go to Bag button")
//    public void userClicksOnTheGoToBagButton() {
//        pdp.clickOnGoToBag();
//    }
//    @And("user clicks on the Remove mark to remove the product form cart")
//    public void userClicksOnTheRemoveMarkToRemoveTheProductFormCart() {
//        cartPage.clickOnRemoveButton();
//    }
//    @And("user clicks on the Remove Button")
//    public void userClicksOnTheRemoveButton() {
//        cartPage.clickOnRemoveButtonOnRemove();
//    }
//    @And("user validates that product removed from the cart page")
//    public void userValidatesThatProductRemovedFromTheCartPage() {
//        String removeProductText = cartPage.getRemoveButtonText();
//        Assert.assertTrue(removeProductText.contains("Product has been Removed"), "Product is not removed");
//        scenario.log("Product is removed");
//    }
//    @And("user clicks on the Move To Wishlist button")
//    public void userClicksOnTheMoveToWishlistButton() {
//        cartPage.clickOnMoveToWishlistButton();
//    }
//    @And("user validates that product moved to wishlist from cart")
//    public void userValidatesThatProductMovedToWishlistFromCart() {
//        String moveToWishlistText = cartPage.getMoveToWishlistText();
//        Assert.assertTrue(moveToWishlistText.contains("added to your wishlist"), "Move To Wishlist is not navigated");
//        scenario.log("Move To Wishlist is Navigated");
//    }
//    @And("user clicks on the All coupons options")
//    public void userClicksOnTheAllCouponsOptions() {
//        cartPage.clickAllCoupon();
//    }
//    @And("user validates tha coupons popup id displayed")
//    public void userValidatesThaCouponsPopupIdDisplayed() {
//        String couponPage = cartPage.getAllCouponsText();
//        Assert.assertTrue(couponPage.contains("Coupons"), "Coupon Popup is not displayed");
//        scenario.log("Coupon Popup is Displayed");
//    }
//    @And("user applies first coupons in the list")
//    public void userAppliesFirstCouponsInTheList() {
//        cartPage.clickOnApplyButton();
//    }
//    @And("user validates that invalid coupon code message is displayed")
//    public void userValidatesThatInvalidCouponCodeMessageIsDisplayed() {
//        String invalidCouponText = cartPage.getInvalidCouponText();
//        Assert.assertTrue(invalidCouponText.contains("Please enter a valid Coupon Code!"), "Coupon Code is valid");
//        scenario.log("Coupon Code is Invalid");
//    }
//    @And("user validates price details is displaying")
//    public void userValidatesPriceDetailsIsDisplaying() {
//        String priceDetails = cartPage.getTotalPriceText();
//        Assert.assertTrue(priceDetails.contains("₹"), "Total Price is not displayed");
//        scenario.log("Product and Price Details: " + priceDetails);
//    }
//    @And("user clicks on the view details")
//    public void userClicksOnTheViewDetails() {
//        cartPage.clickOnViewDetailsButton();
//    }
//    @And("user validates that price details is displaying")
//    public void userValidatesThatPriceDetailsIsDisplaying() {
//        cartPage.printPriceDetails();
//    }
//
//
//
//}
