//package stepDefinitions;
//
//import context.TestContext;
//import io.cucumber.java.Scenario;
//import io.cucumber.java.en.And;
//import io.cucumber.java.en.Then;
//import io.cucumber.java.en.When;
//import org.testng.Assert;
//import pages.ProductDetailsPage;
//import pages.ProductListingPage;
//
//
//public class ProductListingPageSteps {
//
//    TestContext context;
//    Scenario scenario;
//    ProductListingPage plp;
//    ProductDetailsPage pdp;
//
//    public ProductListingPageSteps(TestContext context) {
//
//        this.context = context;
//        this.scenario = context.scenario;
//        this.plp = new ProductListingPage(context.driver);
//        this.pdp = new ProductDetailsPage(context.driver);
//    }
//
//
//    @When("user clicks the Sort option")
//    public void userClicksTheSortOption() {
//        plp.clickSortByButton();
//    }
//    @And("user selects the Price Low to High option")
//    public void userSelectsThePriceLowToHighOption() {
//        plp.clickPriceLowToHighButton();
//    }
//    @And("user validates that the Low to High sort option is applied")
//    public void userValidatesThatTheLowToHighSortOptionIsApplied() {
//        scenario.log("The Low to High sort option is applied");
//    }
//    @Then("user selects the Price High to Low option")
//    public void userSelectsThePriceHighToLowOption() {
//        plp.clickPriceHighToLowButton();
//    }
//    @And("user validates that the High to Low sort option is applied")
//    public void userValidatesThatTheHighToLowSortOptionIsApplied() {
//        scenario.log("The High to Low sort option is applied");
//    }
//    @When("user clicks the Filter option")
//    public void userClicksTheFilterOption() {
//        plp.clickFilterButton();
//    }
//    @Then("user selects the sub categories filter")
//    public void userSelectsTheSubCategoriesFilter() {
//        plp.clickTShirtsButton();
//    }
//    @And("user clicks on the Apply button")
//    public void userClicksOnTheApplyButton() {
//        plp.clickApplyFiltersButton();
//    }
//    @And("user validates that filter applied or not")
//    public void userValidatesThatFilterAppliedOrNot() {
//        String actualFilterApplied = plp.getFilterAppliedText();
//        Assert.assertTrue(actualFilterApplied.contains("T-Shirts"), "Filter not applied");
//        scenario.log("Filter applied");
//    }
//    @Then("user selects the Brands")
//    public void userSelectsTheBrands() {
//        plp.clickIntuneButton();
//    }
//    @And("user selects the Size")
//    public void userSelectsTheSize() {
//        plp.clickXLButton();
//    }
//    @Then("user clicks on the wishlist icon to add product to wishlist")
//    public void userClicksOnTheWishlistIconToAddProductToWishlist() {
//        plp.clickWishlistImageButton();
//    }
//    @And("user validates that product is added to wishlist")
//    public void userValidatesThatProductIsAddedToWishlist() {
//        String actualWishlist = plp.getProductAddedToWishlistText();
//        Assert.assertTrue(actualWishlist.contains("Product is added to the wishlist"), "Product not added to wishlist");
//        scenario.log("Product is added to the wishlist");
//    }
//    @Then("user clicks on the wishlist icon to remove product to wishlist")
//    public void userClicksOnTheWishlistIconToRemoveProductToWishlist() {
//        plp.clickWishlistImageButton();
//    }
//    @And("user validates that product is removed from wishlist")
//    public void userValidatesThatProductIsRemovedFromWishlist() {
//        String actualWishlist = plp.getProductRemovedFromWishlistText();
//        Assert.assertTrue(actualWishlist.contains("Product is added to the wishlist"), "Product not added to wishlist");
//        scenario.log("Product is added to the wishlist");
//    }
//    @Then("user selects the product")
//    public void userSelectsTheProduct() {
//        plp.clickTheProduct();
//    }
//    @Then("user clicks on the similar product icon from the PLP")
//    public void userClicksOnTheSimilarProductIconFromThePLP() {
//        plp.clickTheSimilarProductIcon();
//    }
//    @And("user validates that similar products are displayed")
//    public void userValidatesThatSimilarProductsAreDisplayed() {
//        scenario.log("Similar Products are displayed");
//    }
//    @Then("user scrolls down for three times")
//    public void userScrollsDownForThreeTimes() {
//        for (int i = 0; i <= 3; i++) {
//            plp.scroll("DOWN");
//        }
//    }
//    @And("user clicks on the back to top array")
//    public void userClicksOnTheBackToTopArray() {
//        plp.clickTheBackToTop();
//    }
//}
