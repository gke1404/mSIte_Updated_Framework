package stepDefinitions;

import context.TestContext;
import io.cucumber.java.Scenario;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.HomePage;

public class HomePageSteps {

    TestContext context;
    Scenario scenario;
    HomePage homePage;

    public HomePageSteps(TestContext context) {

        this.context = context;
        this.scenario = context.scenario;
        this.homePage = new HomePage(context.driver);
    }

    @Given("user clicks on the Home button")
    public void user_clicks_on_the_home_button() {
        homePage.clickOnHomeButton();
    }
    @Then("user clicks on the Get Started button")
    public void user_clicks_on_the_get_started_button() {
        homePage.clickGetStarted();
    }
    @Given("user selects the Men category")
    public void user_selects_the_men_category() {
        homePage.clickOnMenCategory();
    }
    @When("user selects the sub category from the men category")
    public void userSelectsTheSubCategoryFromTheMenCategory() {
        homePage.clickOnCasualWear();
    }

}
