//package stepDefinitions;
//
//import context.TestContext;
//import io.cucumber.java.Scenario;
//import io.cucumber.java.en.When;
//import org.testng.Assert;
//import pages.OffersPage;
//
//public class OffersSteps {
//
//    TestContext context;
//    Scenario scenario;
//    OffersPage offersPage;
//
//    public OffersSteps(TestContext context) {
//        this.context = context;
//        this.scenario = context.scenario;
//        this.offersPage = new OffersPage(context.driver);
//    }
//
//    @When("user clicks on the Offers button")
//    public void userClicksOnTheOffersButton() {
//        offersPage.clickOffersTab();
//    }
//    @When("user validates that offers page navigation")
//    public void user_validates_that_offers_page_navigation() {
//        String offersPageText = offersPage.getOffersPageText();
//        Assert.assertTrue(offersPageText.contains("Bargains Store"), "User is not navigated to Offers page");
//        scenario.log("user validates that offers page navigation");
//    }
//    @When("user clicks on the exclusive offers banner")
//    public void user_clicks_on_the_exclusive_offers_banner() {
//        offersPage.clickViewAllProducts();
//    }
//    @When("user clicks on the first banner")
//    public void user_clicks_on_the_first_banner() {
//        offersPage.clickFlatDiscountOne();
//    }
//    @When("user clicks on the second banner")
//    public void user_clicks_on_the_second_banner() {
//        offersPage.clickFlatDiscountTwo();
//    }
//    @When("user clicks on the third banner")
//    public void user_clicks_on_the_third_banner() {
//        offersPage.clickFlatDiscountThree();
//    }
//    @When("user clicks on the fourth banner")
//    public void user_clicks_on_the_fourth_banner() {
//        offersPage.clickFlatDiscountFour();
//    }
//    @When("user clicks on the fifth banner")
//    public void user_clicks_on_the_fifth_banner() {
//        offersPage.clickFlatDiscountFive();
//    }
//    @When("user clicks on the sixth banner")
//    public void user_clicks_on_the_sixth_banner() {
//        offersPage.clickFlatDiscountSix();
//    }
//    @When("user clicks on the first banner from Budget store")
//    public void user_clicks_on_the_first_banner_from_budget_store() {
//        offersPage.clickBudgetStoreFirst();
//    }
//    @When("user clicks on the second banner from Budget store")
//    public void user_clicks_on_the_second_banner_from_budget_store() {
//        offersPage.clickBudgetStoreSecond();
//    }
//    @When("user clicks on the third banner from Budget store")
//    public void user_clicks_on_the_third_banner_from_budget_store() {
//        offersPage.clickBudgetStoreThird();
//    }
//    @When("user clicks on the fourth banner from Budget store")
//    public void user_clicks_on_the_fourth_banner_from_budget_store() {
//        offersPage.clickBudgetStoreFourth();
//    }
//    @When("user clicks on the fifth banner from Budget store")
//    public void user_clicks_on_the_fifth_banner_from_budget_store() {
//        offersPage.clickBudgetStoreFifth();
//    }
//    @When("user clicks on the sixth banner from Budget store")
//    public void user_clicks_on_the_sixth_banner_from_budget_store() {
//        offersPage.clickBudgetStoreSixth();
//    }
//    @When("user clicks on the seventh banner from Budget store")
//    public void user_clicks_on_the_seventh_banner_from_budget_store() {
//        offersPage.clickBudgetStoreSeventh();
//    }
//    @When("user clicks on the eighth banner from Budget store")
//    public void user_clicks_on_the_eighth_banner_from_budget_store() {
//        offersPage.clickBudgetStoreEighth();
//    }
//    @When("user clicks on the ninth banner from Budget store")
//    public void user_clicks_on_the_ninth_banner_from_budget_store() {
//        offersPage.clickBudgetStoreNinth();
//    }
//}
