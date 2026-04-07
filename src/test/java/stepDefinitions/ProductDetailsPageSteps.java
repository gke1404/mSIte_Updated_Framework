package stepDefinitions;

import context.TestContext;
import io.cucumber.java.Scenario;
import io.cucumber.java.en.And;
import io.cucumber.java.en.When;
import org.testng.Assert;
import pages.ProductDetailsPage;


public class ProductDetailsPageSteps {

    TestContext context;
    Scenario scenario;
    ProductDetailsPage pdp;

    public ProductDetailsPageSteps(TestContext context) {

        this.context = context;
        this.scenario = context.scenario;
        this.pdp = new ProductDetailsPage(context.driver);
    }

    @When("user validates that product is navigated to the PDP")
    public void userValidatesThatProductIsNavigatedToThePDP() {
        String pdpText = pdp.getProductName();
        Assert.assertTrue(pdpText.contains("DELIVERY DETAILS"), "Product not navigated to the PDP");
        scenario.log("Product is navigated to the PDP");
    }
    @And("user clicks on the view all option")
    public void userClicksOnTheViewAllOption() {
        pdp.clickViewAll();
    }
    @And("user validates that available offer list")
    public void userValidatesThatAvailableOfferList() {
        String offersText = pdp.getOffersText();
        Assert.assertTrue(offersText.contains("Offers"), "Offer list contains no offers");
        scenario.log("Offer list contains offers");
    }
    @And("user validates that product highlights details")
    public void userValidatesThatProductHighlightsDetails() {
        String productHighlights = pdp.getProductHighlightsText();
        Assert.assertTrue(productHighlights.contains("PRODUCT HIGHLIGHTS"), "Product highlights list contains no highlights");
        scenario.log("Product highlights list contains highlights");
    }
    @And("user validates that similar products widget is display or not")
    public void userValidatesThatSimilarProductsWidgetIsDisplayOrNot() {
        String similarProducts = pdp.getSimilarProductsText();
        Assert.assertTrue(similarProducts.contains("Similar Products"),"Similar products widget not found");
        scenario.log("Similar products widget found");
    }
    @And("user validates that recommended for you products widget is display or not")
    public void userValidatesThatRecommendedForYouProductsWidgetIsDisplayOrNot() {
        String recommendedProducts = pdp.getRecommendedProductsText();
        Assert.assertTrue(recommendedProducts.contains("Recommended for You"),"Recommended products widget not found");
        scenario.log("Recommended products widget found");
    }
    @And("user selects the Size variant")
    public void userSelectsTheSizeVariant() {
        pdp.selectMSize();
    }
    @And("user enters the valid pin code to check")
    public void userEntersTheValidPinCodeToCheck() {
        String pinCode = context.credsLoader.get("pdp.validPinCOde");
        pdp.enterPinCode(pinCode);
        scenario.log("Entered pin code to check: "  + pinCode);
    }
    @And("user clicks on the check option")
    public void userClicksOnTheCheckOption() {
        pdp.clickOnCheck();
    }
    @And("user validates that appreciate error message is displayed")
    public void userValidatesThatAppreciateErrorMessageIsDisplayed() {
        String errorText = pdp.getSelectSizeErrorMessage();
        Assert.assertTrue(errorText.contains("Please select the size variant"),"Error message not displayed");
        scenario.log("Error Message is Displayed: " + errorText);
    }
    @And("user enters the Invalid pin code to check")
    public void userEntersTheInvalidPinCodeToCheck() {
        String pinCode = context.credsLoader.get("pdp.invalidPinCode");
        pdp.enterPinCode(pinCode);
        scenario.log("Entered pin code to check: "  + pinCode);
    }
    @And("user validates that appreciate invalid error message is displayed")
    public void userValidatesThatAppreciateInvalidErrorMessageIsDisplayed() {
        String errorText = pdp.getSelectInvalidErrorMessage();
        Assert.assertTrue(errorText.contains("Please enter a valid pincode"),"Error message not displayed");
        scenario.log("Error Message is Displayed: " + errorText);
    }
    @And("user validates that estimates delivery option is displayed")
    public void userValidatesThatEstimatesDeliveryOptionIsDisplayed() {
        String estimatedDeliveryByText = pdp.getEstimatedDeliveryByText();
        Assert.assertTrue(estimatedDeliveryByText.contains("Estimated Delivery by"),"Estimated delivery option not found");
        scenario.log("Estimated delivery option found: " + estimatedDeliveryByText);
    }

}
