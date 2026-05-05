package pages;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.nativekey.AndroidKey;
import io.appium.java_client.android.nativekey.KeyEvent;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.*;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;
import java.util.Map;


public class LoginPage extends BasePage {

    public final JavascriptExecutor js = (JavascriptExecutor) driver;

    private final By loginButton = By.xpath("//*[contains(text(), 'Login/Signup')]");
    public final By userID = By.id("Mobile Number");
    private final By continueButton = By.xpath("//p[contains(text(), 'Continue')]");
    public final By invalidFormatMsg = By.xpath("//*[contains(text(),'Please enter a valid number')]");
    private final By logout = By.xpath("//*[contains(text(),'LOGOUT')]");
    private final By yesLogout = By.xpath("//button[.//*[normalize-space()='Yes, Log Out'] or normalize-space()='Yes, Log Out'] | //*[@role='button' and (.//*[normalize-space()='Yes, Log Out'] or normalize-space()='Yes, Log Out')] | //*[normalize-space()='Yes, Log Out']");
    private final By invalidOTPMsg = By.xpath("//*[contains(text(), 'Please enter a valid OTP')]");
    @AndroidFindBy(xpath = "//android.widget.Button[@text='Continue']")
    private WebElement continueBtn;

    private final By resendOTP = By.xpath("//div[contains(text(), 'Resend OTP')]");
    public final By uidNotFound = By.xpath("//div[contains(text(),'Cannot find user with uid')]");
    public final By maxOtpAttempts = By.xpath("//div[contains(text(),'Since you have exceeded the maximum OTP attempts')]");
    public final By otpField = By.xpath("//div[contains(text(),'Please enter a valid OTP')]");
    private final By xmark = By.xpath("//img[@alt=\"sheet_component_img\"]");
    private final By iFrame = By.name("HyperServices");


    public LoginPage(AppiumDriver driver) {
        super(driver);
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
    }


    // ---------- Common Actions ----------
    public void clickOnLoginButton() {
        waitForVisibility(loginButton);
        click(loginButton);
    }

    public void enterUserName(String userName) {
        waitForVisibility(userID);
        sendKeys(userID, userName);
    }

    public void clickOnContinueButton() {
        waitForVisibility(continueButton);
        click(continueButton);
    }

//    public void clickOnContinueButtonAndroid() {
//        waitForVisibility(continueBtn);
//        click(continueBtn);
//    }

    public void enterOTP(String otp) {
        for(int i = 0; i < otp.length(); i++) {
            char digit = otp.charAt(i);
            String xpath = "//input[@aria-label='Please enter OTP character " + (i + 1) + "']";
            WebElement otpInput = new WebDriverWait(driver, Duration.ofSeconds(2)).until(ExpectedConditions.elementToBeClickable(By.xpath(xpath)));
            otpInput.click();
            otpInput.sendKeys(String.valueOf(digit));
        }
        hideKeyboardAfterOtpEntry();
    }

    private void hideKeyboardAfterOtpEntry() {
        if (driver instanceof AndroidDriver androidDriver) {
            try {
                if (androidDriver.isKeyboardShown()) {
                    androidDriver.hideKeyboard();
                }
            } catch (WebDriverException exception) {
                androidDriver.pressKey(new KeyEvent(AndroidKey.BACK));
            }
        }
    }

    public String getInvalidMobileNumberMessage() {
        waitForVisibility(invalidFormatMsg);
        return getText(invalidFormatMsg);
    }

    public void clickOnLogoutButton() {
        clickElementWithScroll(logout);
    }

    public void clickOnYesLogoutButton() {
       waitForVisibility(yesLogout);
       click(yesLogout);
    }

    public String getInvalidOtpMessage() {
        waitForVisibility(invalidOTPMsg);
        return getText(invalidOTPMsg);
    }
}
