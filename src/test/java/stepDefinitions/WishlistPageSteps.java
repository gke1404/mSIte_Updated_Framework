//package stepDefinitions;
//
//import context.TestContext;
//import io.cucumber.java.Scenario;
//import io.cucumber.java.en.And;
//import io.cucumber.java.en.Then;
//import io.cucumber.java.en.When;
//import org.testng.Assert;
//import pages.WishlistPage;
//
//public class WishlistPageSteps {
//
//    TestContext context;
//    Scenario scenario;
//    WishlistPage wishlistPage;
//
//    public WishlistPageSteps(TestContext context) {
//        this.context = context;
//        this.scenario = context.scenario;
//        this.wishlistPage = new WishlistPage(context.driver);
//    }
//
//    @When("user clicks on the Wishlist button")
//    public void userClicksOnTheWishlistButton() {
//        wishlistPage.clickWishlist();
//    }
//    @When("user clicks on the wishlist icon from home page")
//    public void userClicksOnTheWishlistIconFromHomePage() {
//        wishlistPage.clickWishlistIcon();
//    }
//    @Then("user validates that wishlist page navigation")
//    public void userValidatesThatWishlistPageNavigation() {
//        String wishlistText = wishlistPage.getWishlistText();
//        Assert.assertTrue(wishlistText.contains("Wishlisted"),  "Wishlist Page is not navigated");
//        scenario.log("Wishlisted Product Count: " + wishlistText);
//    }
//    @And("user clicks on the move to bag button")
//    public void userClicksOnTheMoveToBagButton() {
//        wishlistPage.clickMoveToBag();
//    }
//    @And("user selects the size")
//    public void userSelectsTheSize() {
//        wishlistPage.clickSize();
//    }
//    @And("user clicks on the move th Bag")
//    public void userClicksOnTheMoveThBag() {
//        wishlistPage.clickMoveToBag2();
//    }
//    @And("user validates that product add to bag")
//    public void userValidatesThatProductAddToBag() {
//        String addToBagText = wishlistPage.getAddToBagText();
//        Assert.assertTrue(addToBagText.contains("Product Added to bag"),  "Product not added to Bag");
//        scenario.log("Product added to bag");
//    }
//    @And("user clicks on the remove mark")
//    public void userClicksOnTheRemoveMark() {
//        wishlistPage.clickRemoveIcon();
//    }
//    @And("user clicks on the Remove Item")
//    public void userClicksOnTheRemoveItem() {
//        wishlistPage.clickRemoveItem();
//    }
//    @And("user validates that product removed from wishlist Page")
//    public void userValidatesThatProductRemovedFromWishlistPage() {
//        String removeItemText = wishlistPage.getRemoveItemText();
//        Assert.assertTrue(removeItemText.contains("Removed from your Wishlist"),  "Product not removed from Wishlist");
//        scenario.log("Product removed from wishlist");
//    }
//    @And("user clicks on the wishlist icon from the PDP")
//    public void userClicksOnTheWishlistIconFromThePDP() {
//        wishlistPage.clickWishlistIcon();
//    }
//}
