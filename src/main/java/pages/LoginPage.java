package pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.ios.IOSDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.Map;

public class LoginPage extends BasePage {

    // ---------- Locators ----------
    @AndroidFindBy(accessibility = "Login/Signup")
    @iOSXCUITFindBy(accessibility = "Login/Signup")
    private WebElement loginButton;

    @AndroidFindBy(xpath = "//android.widget.EditText")
    @iOSXCUITFindBy(accessibility = "Mobile Number\n*\n+91\nEnter your mobile number")
    private WebElement username;

    @AndroidFindBy(accessibility = "Continue")
    @iOSXCUITFindBy(accessibility = "Continue")
    private WebElement continueButton;

    @AndroidFindBy(xpath = "//android.view.View[contains(@content-desc,'Total Spends')]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeOther[contains(@name, 'Total Spends')]")
    private WebElement hello;

    @AndroidFindBy(accessibility = "Logout")
    @iOSXCUITFindBy(accessibility = "Logout")
    private WebElement logoutButton;

    @AndroidFindBy(accessibility = "Yes, Logout")
    @iOSXCUITFindBy(accessibility = "Yes, Logout")
    private WebElement yesLogoutButton;

    @AndroidFindBy(accessibility = "OTP Verification")
    @iOSXCUITFindBy(accessibility = "OTP Verification")
    private WebElement otpVerification;

    @AndroidFindBy(accessibility = "Please enter a valid OTP")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Please enter a valid OTP']")
    private WebElement invalidOtpMessage;

    @AndroidFindBy(accessibility = "Resend SMS")
    @iOSXCUITFindBy(accessibility = "Resend SMS")
    private WebElement resendOtpButton;

    @AndroidFindBy(xpath = "//android.widget.ImageView[contains(@content-desc,'OTP has sent!')]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeImage[contains(@name,'OTP has sent!')]")
    private WebElement resendOtpMessage;

    @AndroidFindBy(accessibility = "Account, Tab 5 of 5")
    @iOSXCUITFindBy(accessibility = "Account")
    private WebElement accountButton;

    @AndroidFindBy(xpath = "//android.view.View[contains(@content-desc,'Please enter a valid mobile number')]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeOther[contains(@name,'Please enter a valid mobile number')]")
    private  WebElement invalidMobileNumber;

    public LoginPage(AppiumDriver driver) {
        super(driver);
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
    }

    // ---------- Common Actions ----------
    public void clickOnLoginButton() {
        try {
            waitForVisibility(loginButton);
            safeClick(loginButton);
        } catch (Exception e) {
            if (driver instanceof IOSDriver) {
                ((IOSDriver) driver).executeScript("mobile: tap", Map.of(
                        "x", 195,
                        "y", 215
                ));
            } else {
                throw e;
            }
        }
    }

    public void enterUserName(String user) throws InterruptedException {
        safeClick(username);
        Thread.sleep(500);
        sendKeys(username, user);
    }

    public void clickOnContinueButton() {
        click(continueButton);
    }

    public String getUsername() {
        waitForVisibility(hello);
        return getAttribute(hello);
    }

    public void  clickOnLogoutButton() {
       clickElementWithScroll(logoutButton);
    }

    public void clickOnYesLogoutButton() {
        click(yesLogoutButton);
    }

    public String getInvalidOtpMessage() {
        return getAttribute(invalidOtpMessage);
    }

    public void clickOnResendOtpButton() throws InterruptedException {
        Thread.sleep(25000);
        safeClick(resendOtpButton);
    }

    public String getResendOtpMessage() {
        waitForVisibility(resendOtpMessage);
        return getAttribute(resendOtpMessage);
    }

    public String getInvalidMobileNumberMessage() {
        waitForVisibility(invalidMobileNumber);
        return getAttribute(invalidMobileNumber);
    }

    public boolean isLoggedIn() {
        try {
            waitForVisibility(accountButton);
            click(accountButton);
            waitForVisibility(hello);
            return hello.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public void logout() {
        try {
            waitForVisibility(accountButton);
            click(accountButton);
            clickElementWithScroll(logoutButton);
            safeClick(yesLogoutButton);
        } catch (Exception e) {
            System.out.println("Logout failed or not required");
        }
    }

    // ---------- New Default PIN Method (Cross-platform Safe) ----------
    public void enterPinOneToSix() throws InterruptedException {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        String platformName = driver.getCapabilities().getCapability("platformName").toString();

        if (platformName.equalsIgnoreCase("Android")) {
            // 1. Wait for the OTP header to ensure the screen is loaded
            waitForVisibility(otpVerification);

            // 2. Locate the EditText field using the class name from your DOM
            WebElement otpField = wait.until(ExpectedConditions.elementToBeClickable(
                    AppiumBy.className("android.widget.EditText")));

            // 3. Instead of pressKey, use sendKeys directly on the element
            // This is much more stable for this specific UI structure
            otpField.sendKeys("123456");

        } else if (platformName.equalsIgnoreCase("iOS")) {
            Thread.sleep(2000);
            // iOS remains the same, but always find inside the loop to avoid Stale exceptions
            for (int i = 1; i <= 6; i++) {
                wait.until(ExpectedConditions.elementToBeClickable(
                        AppiumBy.accessibilityId(String.valueOf(i)))).click();
            }
        }
    }
}
