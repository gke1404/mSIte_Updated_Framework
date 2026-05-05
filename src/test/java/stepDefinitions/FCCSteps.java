//package stepDefinitions;
//
//import context.TestContext;
//import io.cucumber.java.Scenario;
//import io.cucumber.java.en.And;
//import io.cucumber.java.en.Then;
//import io.cucumber.java.en.When;
//import org.testng.Assert;
//import pages.FCCPage;
//
//public class FCCSteps {
//
//    TestContext context;
//    Scenario scenario;
//    FCCPage fccPage;
//
//    public FCCSteps(TestContext context) {
//        this.context = context;
//        this.scenario = context.scenario;
//        this.fccPage = new FCCPage(context.driver);
//    }
//
//    @When("user clicks on the FCC strip in the Account page")
//    public void userClicksOnTheFCCStripInTheAccountPage() {
//        fccPage.clickOnFCC();
//    }
//    @Then("user validates that FCC page navigation successfully")
//    public void userValidatesThatFCCPageNavigationSuccessfully() {
//        String fccPageText = fccPage.clickOnFCCPage();
//        Assert.assertTrue(fccPageText.contains("First Citizen Club"), "First Citizen Club Page is not displayed");
//        scenario.log("user validates that FCC page navigation successfully");
//    }
//    @And("user selects the silver edge")
//    public void userSelectsTheSilverEdge() {
//        fccPage.clickSilverEdge();
//    }
//    @And("user validates that silver edge benefits")
//    public void userValidatesThatSilverEdgeBenefits() {
//        String silverEdgeBenefit = fccPage.getSilverEdgeText();
//        Assert.assertTrue(silverEdgeBenefit.contains("All First Connect Benefits Applicable"), "All First Connect Benefits Applicable is not displayed");
//        scenario.log("User validates that silver edge benefits successfully");
//    }
//    @And("user selects the Golden glow")
//    public void userSelectsTheGoldenGlow() {
//        fccPage.clickGoldenGlow();
//    }
//    @Then("user validates that Golden glow benefits")
//    public void userValidatesThatGoldenGlowBenefits() {
//        String goldenGlowBenefit = fccPage.getGoldenGlowText();
//        Assert.assertTrue(goldenGlowBenefit.contains("All Siver Edge Benefits Applicable"),  "All Golden Edge Benefits Applicable is not displayed");
//        scenario.log("User validates that Golden glow benefits successfully");
//    }
//    @And("user selects the Platinum Aura")
//    public void userSelectsThePlatinumAura() {
//        fccPage.clickPlatinumAura();
//    }
//    @And("user validates that Platinum Aura benefits")
//    public void userValidatesThatPlatinumAuraBenefits() {
//        String platinumAura = fccPage.getPlatinumAuraText();
//        Assert.assertTrue(platinumAura.contains("All Golden Glow Benefits Applicable"),  "All Platinum Aura Benefits Applicable is not displayed");
//        scenario.log("User validates that Platinum Aura benefits successfully");
//    }
//    @Then("user clicks on the Gift Card button")
//    public void userClicksOnTheGiftCardButton() {
//        fccPage.clickGiftCard();
//    }
//    @Then("user validates that Gift card page navigation")
//    public void userValidatesThatGiftCardPageNavigation() {
//        String giftCard =  fccPage.getGiftCardText();
//        Assert.assertTrue(giftCard.contains("Products"), "Gift Card Products is not displayed");
//        scenario.log("User validates that Gift card page Navigation successfully");
//    }
//    @Then("user selects the gift card product")
//    public void userSelectsTheGiftCardProduct() {
//        fccPage.clickOnGiftCardProduct();
//    }
//    @When("user enters the first name for Gift")
//    public void userEntersTheFirstNameForGift() {
//        String name1 = context.credsLoader.get("address.firstName");
//        fccPage.enterFirstNameForGift(name1);
//        scenario.log("User enters the first name for Gift: " + name1);
//    }
//    @When("user enters the last name for Gift")
//    public void userEntersTheLastNameForGift() {
//        String name1 = context.credsLoader.get("address.lastName");
//        fccPage.enterLastNameForGift(name1);
//        scenario.log("User enters the last name for Gift: " + name1);
//    }
//    @Then("user enters the Email")
//    public void userEntersTheEmail() {
//        String email = context.credsLoader.get("address.email");
//        fccPage.enterEmail(email);
//        scenario.log("User enters the Email: " + email);
//    }
//    @Then("user enters the Confirm Email")
//    public void userEntersTheConfirmEmail() {
//        String email = context.credsLoader.get("address.email");
//        fccPage.enterEmailConfirm(email);
//        scenario.log("User enters the Email: " + email);
//    }
//    @Then("user clicks on the Proceed button")
//    public void userClicksOnTheProceedButton() {
//        fccPage.clickProceed();
//    }
//    @Then("user validates that error message is displayed if there are other products in your cart")
//    public void userValidatesThatErrorMessageIsDisplayedIfThereAreOtherProductsInTheCart() {
//        String errorMessage = fccPage.getProceedText();
//        Assert.assertTrue(errorMessage.contains("There are other products in your cart"),  "There are no other products in your cart");
//        scenario.log("User validates that error message is displayed successfully");
//    }
//    @When("user clicks on the Gift Card option")
//    public void userClicksOnTheGiftCardOption() {
//        fccPage.clickEGV();
//    }
//}
