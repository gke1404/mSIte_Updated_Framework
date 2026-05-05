//package stepDefinitions;
//
//import context.TestContext;
//import io.cucumber.java.Scenario;
//import io.cucumber.java.en.Then;
//import io.cucumber.java.en.When;
//import org.testng.Assert;
//import pages.DiscoverPage;
//
//public class DiscoverSteps {
//
//    TestContext context;
//    Scenario scenario;
//    DiscoverPage discoverPage;
//
//    public DiscoverSteps(TestContext context) {
//        this.context = context;
//        this.scenario = context.scenario;
//        this.discoverPage = new DiscoverPage(context.driver);
//    }
//
//
//    @When("user clicks on the Discover button")
//    public void user_clicks_on_the_discover_button() {
//        discoverPage.clickDiscoverTab();
//    }
//    @Then("user validates that discover page navigation")
//    public void user_validates_that_discover_page_navigation() {
//        String discoverTabText = discoverPage.getDiscoverTabText();
//        Assert.assertTrue(discoverTabText.contains("Discover"), "User is not navigated to Discover page");
//        scenario.log("user validates that discover page navigation");
//    }
//    @When("user clicks on the Men category")
//    public void user_clicks_on_the_men_category() {
//        discoverPage.clickMen();
//    }
//    @When("user expand the Casual Wear")
//    public void user_expand_the_casual_wear() {
//        discoverPage.clickCasualWear();
//    }
//    @When("user clicks on the show all")
//    public void user_clicks_on_the_show_all() {
//        discoverPage.clickShowAll();
//    }
//    @Then("user validates that casual wear page navigated")
//    public void user_validates_that_casual_wear_page_navigated() {
//       String casualWearText = discoverPage.getCausalWearText();
//       Assert.assertTrue(casualWearText.contains("Casual Wear"), "User is not navigated to Casual Wear page");
//       scenario.log("user validates that casual wear page navigation");
//    }
//    @When("user expand the Indian and Festive Wear")
//    public void user_expand_the_indian_and_festive_wear() {
//        discoverPage.clickIndianWear();
//    }
//    @Then("user validates that Indian and festive Wear page navigated")
//    public void user_validates_that_indian_and_festive_wear_page_navigated() {
//        String indianWearText = discoverPage.getIndianWearText();
//        Assert.assertTrue(indianWearText.contains("Indian"), "User is not navigated to Indian page");
//        scenario.log("user validates that Indian and festive wear page navigation");
//    }
//    @When("user clicks on the Women category")
//    public void user_clicks_on_the_women_category() {
//        discoverPage.clickWomen();
//    }
//    @When("user expand the Western Wear")
//    public void user_expand_the_western_wear() {
//        discoverPage.clickWesternWear();
//    }
//    @Then("user validates that Western Wear page navigated")
//    public void user_validates_that_western_wear_page_navigated() {
//        String westernWearText = discoverPage.getWesternWearText();
//        Assert.assertTrue(westernWearText.contains("Westernwear"), "User is not navigated to Western Wear page");
//        scenario.log("user validates that western wear page navigation");
//    }
//    @When("user expand the Athleisure Wear")
//    public void user_expand_the_athleisure_wear() {
//        discoverPage.clickAthleisure();
//    }
//    @Then("user validates that Athleisure page navigated")
//    public void user_validates_that_athleisure_page_navigated() {
//        String athileisureText = discoverPage.getAthleisureText();
//        Assert.assertTrue(athileisureText.contains("Athleisure"), "User is not navigated to Athleisure page");
//        scenario.log("user validates that athleisure page navigation");
//    }
//    @When("user clicks on the Kids category")
//    public void user_clicks_on_the_kids_category() {
//        discoverPage.clickKids();
//    }
//    @When("user expand the Girls")
//    public void user_expand_the_girls() {
//        discoverPage.clickGirl();
//    }
//    @Then("user validates that Girls page navigated")
//    public void user_validates_that_girls_page_navigated() {
//        String girlText = discoverPage.getGirlText();
//        Assert.assertTrue(girlText.contains("Girl"), "User is not navigated to Girl page");
//        scenario.log("user validates that girl page navigation");
//    }
//    @When("user expand the Boys")
//    public void user_expand_the_boys() {
//        discoverPage.clickBoys();
//    }
//    @Then("user validates that Boys page navigated")
//    public void user_validates_that_boys_page_navigated() {
//        String boysText = discoverPage.getBoysText();
//        Assert.assertTrue(boysText.contains("Boys"), "User is not navigated to Boys page");
//        scenario.log("user validates that Boys page navigation");
//    }
//    @When("user clicks on the Beauty category")
//    public void user_clicks_on_the_beauty_category() {
//        discoverPage.clickBeauty();
//    }
//    @When("user expand the Makeup")
//    public void user_expand_the_makeup() {
//        discoverPage.clickMakeup();
//    }
//    @Then("user validates that Makeup page navigated")
//    public void user_validates_that_makeup_page_navigated() {
//        String makeupText = discoverPage.getMakeupText();
//        Assert.assertTrue(makeupText.contains("Makeup"), "User is not navigated to Makeup page");
//        scenario.log("user validates that makeup page navigation");
//    }
//    @When("user expand the Skin")
//    public void user_expand_the_skin() {
//        discoverPage.clickSkin();
//    }
//    @Then("user validates that Skin page navigated")
//    public void user_validates_that_skin_page_navigated() {
//        String skinText = discoverPage.getSkinText();
//        Assert.assertTrue(skinText.contains("Skin"), "User is not navigated to Skin page");
//        scenario.log("user validates that skin page navigation");
//    }
//    @When("user clicks on the Watches category")
//    public void user_clicks_on_the_watches_category() {
//        discoverPage.clickWatches();
//    }
//    @When("user expand the Mens Watches")
//    public void user_expand_the_mens_watches() {
//        discoverPage.clickMenWatches();
//    }
//    @Then("user validates that Mens watches page navigated")
//    public void user_validates_that_mens_watches_page_navigated() {
//        String menWatchesText = discoverPage.getMenWatchesText();
//        Assert.assertTrue(menWatchesText.contains("Watches"), "User is not navigated to Mens watches page");
//        scenario.log("user validates that mens watches page navigation");
//    }
//    @When("user expand the Women Watches")
//    public void user_expand_the_women_watches() {
//        discoverPage.clickWomenWatches();
//    }
//    @Then("user validates that Women watches page navigated")
//    public void user_validates_that_women_watches_page_navigated() {
//        String menWatchesText = discoverPage.getMenWatchesText();
//        Assert.assertTrue(menWatchesText.contains("Watches"), "User is not navigated to Womens watches page");
//        scenario.log("user validates that womens watches page navigation");
//    }
//    @When("user expand the Kids Watches")
//    public void user_expand_the_kids_watches() {
//        discoverPage.clickKidsWatches();
//    }
//    @Then("user validates that Kids watches page navigated")
//    public void user_validates_that_kids_watches_page_navigated() {
//        String menWatchesText = discoverPage.getMenWatchesText();
//        Assert.assertTrue(menWatchesText.contains("Watches"), "User is not navigated to Kids watches page");
//        scenario.log("user validates that kids watches page navigation");
//    }
//    @When("user clicks on the Gifts category")
//    public void user_clicks_on_the_gifts_category() {
//        discoverPage.clickGifts();
//    }
//    @When("user expand the Gifts For Her")
//    public void user_expand_the_gifts_for_her() {
//        discoverPage.clickGiftsForHer();
//    }
//    @Then("user validates that gifts page navigated")
//    public void user_validates_that_gifts_page_navigated() {
//        String giftsForHerText = discoverPage.getGiftsForHerText();
//        Assert.assertTrue(giftsForHerText.contains("gifts"), "User is not navigated to Gifts page");
//        scenario.log("user validates that gifts page navigation");
//    }
//    @When("user expand the Gifts For Him")
//    public void user_expand_the_gifts_for_him() {
//        discoverPage.clickGiftsForHim();
//    }
//    @When("user clicks on the Home category")
//    public void user_clicks_on_the_home_category() {
//        discoverPage.clickHome();
//    }
//    @When("user expand the Bedding")
//    public void user_expand_the_bedding() {
//        discoverPage.clickBedding();
//    }
//    @Then("user validates that  page navigated")
//    public void user_validates_that_page_navigated() {
//        String beddingText = discoverPage.getBeddingText();
//        Assert.assertTrue(beddingText.contains("Bedding"), "User is not navigated to Bedding page");
//        scenario.log("user validates that page navigation");
//    }
//    @When("user expand the living")
//    public void user_expand_the_living() {
//        discoverPage.clickLiving();
//    }
//    @Then("user validates that living page navigated")
//    public void user_validates_that_living_page_navigated() {
//        String livingText = discoverPage.getLivingText();
//        Assert.assertTrue(livingText.contains("Living"), "User is not navigated to Living page");
//        scenario.log("user validates that living page navigation");
//    }
//    @When("user expand the Formal")
//    public void user_expand_the_formal() {
//        discoverPage.clickFormalWear();
//    }
//    @Then("user validates that Formal  Wear page navigated")
//    public void user_validates_that_formal_wear_page_navigated() {
//        String formalWearText = discoverPage.getFormalWearText();
//        Assert.assertTrue(formalWearText.contains("Formal Wear"), "User is not navigated to Formal Wear page");
//        scenario.log("user validates that Formal Wear page navigation");
//    }
//    @When("user expand the Winter Wear")
//    public void user_expand_the_winter_wear() {
//        discoverPage.clickWinterWear();
//    }
//    @Then("user validates that Winter page navigated")
//    public void user_validates_that_winter_page_navigated() {
//        String winterWearText = discoverPage.getWinterWearText();
//        Assert.assertTrue(winterWearText.contains("Winterwear"), "User is not navigated to Winter wear page");
//        scenario.log("user validates that Winter page navigation");
//    }
//    @When("user expand the Kids Accessories")
//    public void user_expand_the_kids_accessories() {
//        discoverPage.clickKidsAccessories();
//    }
//    @Then("user validates that Kids Accessories page navigated")
//    public void user_validates_that_kids_accessories_page_navigated() {
//        String kidsAccessoriesText = discoverPage.getKidsAccessoriesText();
//        Assert.assertTrue(kidsAccessoriesText.contains("Kids Accessories"), "User is not navigated to Kids Accessories page");
//        scenario.log("user validates that Kids Accessories page");
//    }
//    @When("user expand the Hair")
//    public void user_expand_the_hair() {
//        discoverPage.clickHair();
//    }
//    @Then("user validates that Hair page navigated")
//    public void user_validates_that_hair_page_navigated() {
//        String hairText = discoverPage.getHairText();
//        Assert.assertTrue(hairText.contains("Hair"), "User is not navigated to Hair page");
//        scenario.log("user validates that Hair page navigation");
//    }
//    @Then("user expand the House Warming Gift")
//    public void user_expand_the_house_warming_gift() {
//        discoverPage.clickHouseWarmGifts();
//    }
//}
