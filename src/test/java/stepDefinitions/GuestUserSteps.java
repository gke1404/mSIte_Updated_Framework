//package stepDefinitions;
//
//import context.TestContext;
//import io.cucumber.java.Scenario;
//import io.cucumber.java.en.When;
//import org.testng.Assert;
//import pages.GuestUserPage;
//
//public class GuestUserSteps {
//
//    TestContext context;
//    Scenario scenario;
//    GuestUserPage gup;
//
//    public GuestUserSteps(TestContext context) {
//        this.context = context;
//        this.scenario = context.scenario;
//        this.gup = new GuestUserPage(context.driver);
//    }
//
//    @When("user should see the login pop up for sign in")
//    public void UserShouldSeeTheLoginPopUpForSignIn() {
//        String login = gup.getLoginPopUpText();
//        Assert.assertTrue(login.contains("Login or Signup"), "User already logged in");
//        scenario.log("Guest User can see the login pop up for sign in");
//    }
//}
