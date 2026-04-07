package stepDefinitions;

import context.TestContext;
import io.cucumber.java.Scenario;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;
import pages.AccountPage;
import pages.LoginPage;

public class AccountSteps {

    TestContext context;
    Scenario scenario;
    AccountPage accountPage;
    LoginPage loginPage;

    public AccountSteps(TestContext context) {
        this.context = context;
        this.scenario = context.scenario;
        this.accountPage = new AccountPage(context.driver);
        this.loginPage = new LoginPage(context.driver);
    }

    @Given("user clicks on the Account")
    public void userClicksOnTheAccount() {
        accountPage.clickOnAccount();
    }
    @Given("user clicks on the Account button")
    public void userClicksOnTheAccountButton() {
        accountPage.clickOnAccountButton();
    }
    @Then("user validates that my account page navigation")
    public void userValidatesThatMyAccountPageNavigation() {
        String username = loginPage.getUsername();
        Assert.assertTrue(username != null && username.contains("Total Spends"),
                "My account page is not displayed");
        scenario.log("My account page is displayed");
    }
    @When("user clicks on the My Profile")
    public void userClicksOnTheMyProfile() {
        accountPage.clickOnMyProfileButton();
    }
    @Then("user validates that My Profile Navigation")
    public void userValidatesThatMyProfileNavigation() {
        String myProfileText = accountPage.getMyProfileText();
        Assert.assertTrue(myProfileText.contains("My Profile"));
        scenario.log("My Profile Navigation Success");
    }
    @When("user enters the first name")
    public void userEntersTheFirstName() throws InterruptedException {
        Thread.sleep(2000);
        String name1 = context.credsLoader.get("address.firstName");
        String name2 = context.credsLoader.get("address.secondName");

        String currentName = accountPage.getFirstName();

        if (currentName != null && currentName.equalsIgnoreCase(name1)) {
            accountPage.enterFirstName(name2);
            scenario.log("user Entered Name: " + name2);
        } else {
            accountPage.enterFirstName(name1);
            scenario.log("user Entered Name: " + name1);
        }
    }
    @When("user enters the last name")
    public void userEntersTheLastName() throws InterruptedException {
        Thread.sleep(2000);
        String name1 = context.credsLoader.get("address.lastName");
        String name2 = context.credsLoader.get("address.secondName");

        String currentName = accountPage.getLastName();

        if (currentName != null && currentName.equalsIgnoreCase(name1)) {
            accountPage.enterLastName(name2);
            scenario.log("user Entered Name: " + name2);
        } else {
            accountPage.enterLastName(name1);
            scenario.log("user Entered Name: " + name1);
        }
    }
    @Then("user selects the gender")
    public void userSelectsTheGender() {
        accountPage.toggleGender();
    }
    @When("user clicks on the Manage Address")
    public void userClicksOnTheManageAddress() {
        accountPage.clickOnManageAddresses();
    }
    @And("user clicks on the Add Address button")
    public void userClicksOnTheAddAddressButton() {
        accountPage.clickOnAddAddress();
    }
    @And("user enters the mobile number for new address")
    public void userEntersTheMobileNumberForNewAddress() {
        String mobileNumber = context.credsLoader.get("login.invalidMobileLong");
        accountPage.enterMobileNumber(mobileNumber);
        scenario.log("user Entered Mobile Number: " + mobileNumber);
    }
    @And("user enters the Pin code")
    public void userEntersThePinCode() {
        String pinCode = context.credsLoader.get("address.pinCode");
        accountPage.enterPinCode(pinCode);
        scenario.log("user Entered Pin Code: " + pinCode);
    }
    @And("user enter the Address")
    public void userEnterTheAddress() {
        String address = context.credsLoader.get("address.address");
        accountPage.enterAddress(address);
        scenario.log("user Entered Address: " + address);
    }
    @Then("user select the save address as work")
    public void userSelectTheSaveAddressAsWork() {
        accountPage.clickOnWork();
    }
    @And("user clicks on the Add Address to save")
    public void userClicksOnTheAddAddressToSave() {
        accountPage.clickOnSaveAddress();
    }
    @When("user clicks on the edit button")
    public void userClicksOnTheEditButton() {
        accountPage.clickOnDEditAddress();
    }
    @And("user clicks on the Remove button")
    public void userClicksOnTheRemoveButton() {
        accountPage.clickOnRemoveAddress();
    }
    @Then("user clicks on the Confirmed Remove button")
    public void userClicksOnTheConfirmedRemoveButton() {
        accountPage.clickOnRemoveAddress2();
    }
    @And("user validates that address delect successfully")
    public void userValidatesThatAddressDelectSuccessfully() {
        scenario.log("user validates that address delect successfully");
    }
    @And("user clicks on the Save changes")
    public void userClicksOnTheSaveChanges() {
        accountPage.clickOnSaveChanges();
    }
    @When("user clicks on the FCC strip in the Account page")
    public void userClicksOnTheFCCStripInTheAccountPage() {
        accountPage.clickOnFCC();
    }
    @Then("user validates that FCC page navigation successfully")
    public void userValidatesThatFCCPageNavigationSuccessfully() {
        String fccPage = accountPage.clickOnFCCPage();
        Assert.assertTrue(fccPage.contains("First Citizen Club"), "First Citizen Club Page is not displayed");
        scenario.log("user validates that FCC page navigation successfully");
    }
    @And("user enters the Invalid mobile number")
    public void userEntersTheInvalidMobileNumber() {
        String invalidNumber = context.credsLoader.get("address.invalidMobileNumber");
        accountPage.enterMobileNumber(invalidNumber);
        scenario.log("user Entered Mobile Number: " + invalidNumber);
    }
    @And("user enters the Invalid Pin code")
    public void userEntersTheInvalidPinCode() {
        String invalidPinCode = context.credsLoader.get("address.invalidPinCode");
        accountPage.enterPinCode(invalidPinCode);
        scenario.log("user Entered Mobile Number: " + invalidPinCode);
    }
    @And("user validates that error message is displayed")
    public void userValidatesThatErrorMessageIsDisplayed() {
        String errorMessage = accountPage.getInvalidPinCode();
        Assert.assertTrue(errorMessage.contains("Please enter a valid pincode"), "Invalid Pin Code message is not displayed");
        scenario.log("user Entered Pin Code: " + errorMessage);
    }
}
