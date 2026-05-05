//package stepDefinitions;
//
//import context.TestContext;
//import io.cucumber.java.Scenario;
//import io.cucumber.java.en.Then;
//import io.cucumber.java.en.When;
//import org.testng.Assert;
//import pages.MyOrderPage;
//
//public class MyOrdersSteps {
//
//    TestContext context;
//    Scenario scenario;
//    MyOrderPage mop;
//
//    public MyOrdersSteps(TestContext context) {
//        this.context = context;
//        this.scenario = context.scenario;
//        this.mop = new MyOrderPage(context.driver);
//    }
//
//    @When("user clicks on the My Orders button")
//    public void userClicksOnTheMyOrdersButton() {
//        mop.clickMyOrders();
//    }
//    @Then("user validates that My Orders page navigation")
//    public void userValidatesThatMyOrdersPageNavigation() {
//        String text = mop.getMyOrdersText();
//        Assert.assertTrue(text.contains("My Orders"), "My Orders page is not navigated");
//        scenario.log("My Orders page is displayed");
//    }
//    @When("user clicks on the in store option")
//    public void userClicksOnTheInStoreOption() {
//        mop.clickInStore();
//    }
//    @Then("user validates that product list is displays")
//    public void userValidatesThatProductListIsDisplays() {
//        String text = mop.getInStoreText();
//        Assert.assertFalse(text.contains("No recent orders"), "Product List is not displayed or user may not purchased product from the store");
//        scenario.log("Product List is displayed");
//    }
//    @Then("user clicks on the Get Shopping button")
//    public void userClicksOnTheGetShoppingButton() {
//        mop.clickShopping();
//    }
//}
