//package stepDefinitions;
//
//import context.TestContext;
//import io.cucumber.java.Scenario;
//import io.cucumber.java.en.And;
//import io.cucumber.java.en.Then;
//import org.testng.Assert;
//import pages.CheckoutPage;
//
//public class CheckoutSteps {
//
//    TestContext context;
//    Scenario scenario;
//    CheckoutPage checkoutPage;
//
//    public CheckoutSteps(TestContext context) {
//        this.context = context;
//        this.scenario = context.scenario;
//        this.checkoutPage = new CheckoutPage(context.driver);
//    }
//
//    @And("user clicks on the Place Order button")
//    public void userClicksOnThePlaceOrderButton() {
//        checkoutPage.clickPlaceOrder();
//    }
//    @And("user validates that address page navigation")
//    public void userValidatesThatAddressPageNavigation() {
//        String addressPage = checkoutPage.getDeliveryOption();
//        Assert.assertTrue(addressPage.contains("DELIVERY & PICKUP OPTIONS"), "Address Page is not navigated");
//        scenario.log("Address page is navigated");
//    }
//    @And("user clicks on the Change button")
//    public void userClicksOnTheChangeButton() {
//        checkoutPage.clickChange();
//    }
//    @And("user clicks on the Add new address option")
//    public void userClicksOnTheAddNewAddressOption() {
//        checkoutPage.clickAddNewAddress();
//    }
//    @Then("user validates that delivery estimate is displays")
//    public void userValidatesThatDeliveryEstimateIsDisplays() {
//        String deliveryEstimateDate = checkoutPage.getEstimatedDelivery();
//        Assert.assertTrue(deliveryEstimateDate.contains("Estimated Delivery"),  "Delivery Estimate is not displayed");
//        scenario.log("Expected Delivery Date: " + deliveryEstimateDate);
//    }
//    @Then("user validates that Payment page is navigated")
//    public void userValidatesThatPaymentPageIsNavigated() {
//        String paymentPage = checkoutPage.getPaymentPage();
//        Assert.assertTrue(paymentPage.contains("Total Payable Amount"), "Payment Page is not navigated");
//        scenario.log("Payment Page is navigated");
//    }
//    @Then("user clicks on the view details for price")
//    public void userClicksOnTheViewDetailsForPrice() {
//        checkoutPage.clickViewDetails();
//    }
//    @Then("user selects the PhonePe option")
//    public void userSelectsThePhonePeOption() {
//        checkoutPage.clickPhonePe();
//    }
//    @Then("user clicks on the Proceed to Pay button")
//    public void userClicksOnTheProceedToPayButton() {
//        checkoutPage.clickProceedToPay();
//    }
//}
