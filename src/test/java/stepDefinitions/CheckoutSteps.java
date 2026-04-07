package stepDefinitions;

import context.TestContext;
import io.cucumber.java.PendingException;
import io.cucumber.java.Scenario;
import io.cucumber.java.en.And;
import org.testng.Assert;
import pages.CheckoutPage;

public class CheckoutSteps {

    TestContext context;
    Scenario scenario;
    CheckoutPage checkoutPage;

    public CheckoutSteps(TestContext context) {
        this.context = context;
        this.scenario = context.scenario;
        this.checkoutPage = new CheckoutPage(context.driver);
    }

    @And("user clicks on the Place Order button")
    public void userClicksOnThePlaceOrderButton() {
        checkoutPage.clickPlaceOrder();
    }
    @And("user validates that address page navigation")
    public void userValidatesThatAddressPageNavigation() {
        String addressPage = checkoutPage.getDeliveryOption();
        Assert.assertTrue(addressPage.contains("DELIVERY & PICKUP OPTIONS"), "Address Page is not navigated");
        scenario.log("Address page is navigated");
    }
    @And("user clicks on the Change button")
    public void userClicksOnTheChangeButton() {
        checkoutPage.clickChange();
    }
    @And("user clicks on the Add new address option")
    public void userClicksOnTheAddNewAddressOption() {
        checkoutPage.clickAddNewAddress();
    }
}
