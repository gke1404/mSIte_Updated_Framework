//package stepDefinitions;
//
//import context.TestContext;
//import io.cucumber.java.Scenario;
//import io.cucumber.java.en.Then;
//import io.cucumber.java.en.When;
//import org.testng.Assert;
//import pages.LuxePage;
//
//public class LuxeSteps {
//
//    TestContext context;
//    Scenario scenario;
//    LuxePage luxPage;
//
//    public LuxeSteps(TestContext context) {
//        this.context = context;
//        this.scenario = context.scenario;
//        this.luxPage = new LuxePage(context.driver);
//    }
//
//    @Then("user validates that Luxe page navigation after login")
//    public void user_validates_that_luxe_page_navigation_after_login() {
//        String luxeText = luxPage.getLuxeBrandsPage();
//        Assert.assertTrue(luxeText.contains("All"), "User is not navigated to Luxe Brands page");
//        scenario.log("user validates that Luxe page navigation");
//    }
//    @Then("user clicks on the Luxe button")
//    public void user_clicks_on_the_luxe_button() {
//        luxPage.clickLuxeButton();
//    }
//    @When("user clicks on the All option")
//    public void user_clicks_on_the_all_option() {
//        luxPage.clickAllCouponsOption();
//    }
//    @Then("user validates that Luxe page navigation")
//    public void user_validates_that_luxe_page_navigation() {
//        String luxeText = luxPage.getLuxeBrandsPageText();
//        Assert.assertTrue(luxeText.contains("Luxe Brands"), "User is not navigated to Luxe Brands page");
//        scenario.log("user validates that Luxe page navigation from All option");
//    }
//    @When("user clicks on the Men option")
//    public void user_clicks_on_the_men_option() {
//        luxPage.clickMen();
//    }
//    @When("user clicks on the Women option")
//    public void user_clicks_on_the_women_option() {
//        luxPage.clickWomen();
//    }
//    @When("user clicks on the Sun Glasses option")
//    public void user_clicks_on_the_sun_glasses_option() {
//        luxPage.clickSunglasses();
//    }
//    @When("user clicks on the Fragrance banner")
//    public void user_clicks_on_the_fragrance_banner() {
//        luxPage.clickFragranceBanner();
//    }
//    @Then("user validates that fragrance page navigation")
//    public void user_validates_that_fragrance_page_navigation() {
//        String fragranceText = luxPage.getFragranceBannerText();
//        Assert.assertTrue(fragranceText.contains("Fragrances"), "User is not navigated to Fragrance page");
//        scenario.log("user validates that fragrance page navigation");
//    }
//    @When("user clicks on the Watches banner")
//    public void user_clicks_on_the_watches_banner() {
//        luxPage.clickWatchesBanner();
//    }
//    @Then("user validates that watches page navigation")
//    public void user_validates_that_watches_page_navigation() {
//        String watchesText = luxPage.getWatchesBannerText();
//        Assert.assertTrue(watchesText.contains("Watches"), "User is not navigated to Watches page");
//        scenario.log("user validates that watches page navigation");
//    }
//    @When("user clicks on the New Arrival gant Banner")
//    public void user_clicks_on_the_new_arrival_gant_banner() {
//        luxPage.clickGant();
//    }
//    @Then("user validates that gant banner navigation")
//    public void user_validates_that_gant_banner_navigation() {
//        String gantText = luxPage.getGantPage();
//        Assert.assertTrue(gantText.contains("GANT"), "User is not navigated to Gant page");
//        scenario.log("user validates that gant banner navigation");
//    }
//    @When("user clicks on the New Arrival Forever New Banner")
//    public void user_clicks_on_the_new_arrival_forever_new_banner() {
//        luxPage.clickForeverNew();
//    }
//    @Then("user validates that Forever new banner navigation")
//    public void user_validates_that_forever_new_banner_navigation() {
//        String foreverNewText = luxPage.getForeverNewPage();
//        Assert.assertTrue(foreverNewText.contains("Forever New"), "User is not navigated to Forever New page");
//        scenario.log("user validates that forever new banner navigation");
//    }
//    @When("user clicks on the explore all option")
//    public void user_clicks_on_the_explore_all_option() {
//        luxPage.clickExploreAll();
//    }
//
//}
