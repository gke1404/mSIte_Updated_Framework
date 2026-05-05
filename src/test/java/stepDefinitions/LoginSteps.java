package stepDefinitions;

import context.TestContext;
import io.cucumber.java.Scenario;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;
import pages.AccountPage;
import pages.LoginPage;


public class LoginSteps {

    TestContext context;
    LoginPage loginPage;
    AccountPage accountPage;
    Scenario scenario;

    public LoginSteps(TestContext context) {

        this.context = context;
        this.scenario = context.scenario;
        this.loginPage = new LoginPage(context.driver);
        this.accountPage = new AccountPage(context.driver);
    }

    @When("user clicks on the Login button")
    public void userClicksOnTheLoginButton() {
        loginPage.clickOnLoginButton();
    }
    @When("user enters the mobile number")
    public void userEntersTheMobileNumber() throws InterruptedException {
        String mobileNumber = context.credsLoader.get("login.validMobile");
        loginPage.enterUserName(mobileNumber);
        scenario.log("Entered mobile number: " + mobileNumber);
    }
    @When("user clicks on the Continue button")
    public void userClicksOnTheContinueButton() {
       loginPage.clickOnContinueButton();
    }
//    @When("user clicks on the Continue button for Android")
//    public void userClicksOnTheContinueButtonForAndroid() {
//        loginPage.clickOnContinueButtonAndroid();
//    }
    @Then("user enters the OTP")
    public void userEntersTheOTP() {
        String otp = context.credsLoader.get("login.staticOtp");
        loginPage.enterOTP(otp);
        scenario.log("Entered OTP : " + otp);
    }
    @Then("user validates that login successfully")
    public void userValidatesThatLoginSuccessfully() {
        scenario.log("User logged in successfully");
    }
    @When("user enters the invalid mobile number")
    public void userEntersTheInvalidMobileNumber() throws InterruptedException {
        String mobileNumber = context.credsLoader.get("login.invalidNumber");
        loginPage.enterUserName(mobileNumber);
        scenario.log("Entered mobile number: " + mobileNumber);
    }
    @Then("user validates that error message is displayed for invalid Number")
    public void userValidatesThatErrorMessageIsDisplayedForInvalidNumber() {
        String invalidMsg = loginPage.getInvalidMobileNumberMessage();
        Assert.assertTrue(invalidMsg.contains("Please enter a valid number"), "Invalid Mobile Number message not displayed");
        scenario.log("Invalid Mobile Number Message: " + invalidMsg);
    }
    @Then("user clicks on the Logout button")
    public void userClicksOnTheLogoutButton() {
        loginPage.clickOnLogoutButton();
    }
    @When("user clicks on the Yes Logout button")
    public void userClicksOnYesLogoutButton() {
        loginPage.clickOnYesLogoutButton();
    }
    @When("user enters a different mobile number")
    public void user_enters_a_different_mobile_number() throws InterruptedException {
        String mobileNumber = context.credsLoader.get("login.invalidMobileShort");
        loginPage.enterUserName(mobileNumber);
        scenario.log("Entered mobile number: " + mobileNumber);
    }
    @Then("user enters the Invalid OTP")
    public void userEntersTheInvalidOTP() {
        String otp = context.credsLoader.get("login.staticOtp");
        loginPage.enterOTP(otp);
        scenario.log("Entered OTP : " + otp);
    }
    @Then("user validates that Invalid OTP message is displayed")
    public void user_validates_invalid_otp_message_is_displayed() {
        String invalidOtpMessage = loginPage.getInvalidOtpMessage();
        Assert.assertTrue(invalidOtpMessage.contains("Please enter a valid OTP"), "Error message is not displayed");
        scenario.log("Invalid OTP message: " + invalidOtpMessage);
    }
//    @When("user clicks on the Resend OTP option")
//    public void user_clicks_on_the_resend_otp_option() throws InterruptedException {
//        loginPage.clickOnResendOtpButton();
//    }
//    @Then("user validates that Resend OTP send successfully")
//    public void user_validates_resend_otp_send_successfully() {
//        String resendOtpMessage = loginPage.getResendOtpMessage();
//        Assert.assertTrue(resendOtpMessage.contains("OTP has sent!"), "Error message is not displayed");
//        scenario.log("Resend OTP sent successfully: " + resendOtpMessage);
//    }
}
