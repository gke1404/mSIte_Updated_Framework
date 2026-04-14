package pages;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.ios.IOSDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

public class AccountPage extends BasePage {

    @AndroidFindBy(accessibility = "Account, Tab 5 of 5")
    @iOSXCUITFindBy(accessibility = "Account")
    private WebElement accountButton;

    @AndroidFindBy(xpath = "//android.widget.ImageView[contains(@content-desc,'Profile')]")
    @iOSXCUITFindBy(accessibility = "Profile\nManage your profile details")
    private WebElement myProfile;

    @AndroidFindBy(xpath = "//android.view.View[contains(@content-desc,'My Profile')]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='First Name']")
    private WebElement myProfilePage;

    @AndroidFindBy(xpath = "(//android.widget.EditText)[1]")
    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeOther//XCUIElementTypeTextField[1])[1]")
    private WebElement firstName;

    @AndroidFindBy(xpath = "(//android.widget.EditText)[2]")
    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeOther//XCUIElementTypeTextField[2])[1]")
    private WebElement lastName;

    @AndroidFindBy(accessibility = "Male")
    @iOSXCUITFindBy(accessibility = "Male")
    private WebElement genderMale;

    @AndroidFindBy(accessibility = "Female")
    @iOSXCUITFindBy(accessibility = "Female")
    private WebElement genderFemale;

    @AndroidFindBy(accessibility = "Update Changes")
    @iOSXCUITFindBy(accessibility = "Update Changes")
    private WebElement updateChanges;

    @AndroidFindBy(xpath = "(//android.widget.EditText)[3]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeTextField[contains(@name,'+91')]")
    private WebElement mobileNumber;

    @AndroidFindBy(xpath = "//android.widget.ImageView[contains(@content-desc,'Manage Addresses')]")
    @iOSXCUITFindBy(accessibility = "Manage Addresses\nManage your saved addresses")
    private WebElement manageAddresses;

    @AndroidFindBy(accessibility = "Add Address")
    @iOSXCUITFindBy(accessibility = "Add Address")
    private WebElement addAddress;

    @AndroidFindBy(xpath = "(//android.widget.EditText)[4]")
    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeOther//XCUIElementTypeTextField)[4]")
    private WebElement pinCode;

    @AndroidFindBy(xpath = "(//android.widget.EditText)[5]")
    @iOSXCUITFindBy(accessibility = "Enter Address")
    private WebElement addressBox;

    @AndroidFindBy(accessibility = "Work")
    @iOSXCUITFindBy(accessibility = "Work")
    private WebElement work;

    @AndroidFindBy(xpath = "(//android.view.View[@content-desc='Add Address'])[2]")
    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeStaticText[@name='Add Address'])[2]")
    private WebElement addAddress2;

    @AndroidFindBy(xpath = "(//android.widget.ImageView[@content-desc='Edit'])[2]")
    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeImage[@name='Edit'])[2]")
    private WebElement editAddress;

    @AndroidFindBy(accessibility = "Save changes")
    @iOSXCUITFindBy(accessibility = "Save changes")
    private WebElement saveChanges;

    @AndroidFindBy(xpath = "(//android.widget.ImageView[@content-desc='Remove'])[2]")
    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeImage[@name='Remove'])[2]")
    private WebElement removeAddress;

    @AndroidFindBy(accessibility = "Remove Address")
    @iOSXCUITFindBy(accessibility = "Remove Address")
    private WebElement removeAddress2;

    @AndroidFindBy(accessibility = "*Please enter a valid pincode")
    @iOSXCUITFindBy(accessibility = "*Please enter a valid pincode")
    private WebElement pinCodeInput;

    @AndroidFindBy(accessibility = "Help & Support\nNeed assistance? Reach Out, and we're here to help!")
    @iOSXCUITFindBy(accessibility = "Help & Support\nNeed assistance? Reach Out, and we're here to help!")
    private WebElement help;

    @AndroidFindBy(accessibility = "Help & Support")
    @iOSXCUITFindBy(accessibility = "Help & Support")
    private WebElement helpPage;

    @AndroidFindBy(accessibility = "My Wallet\nCheck your SS Wallet balance")
    @iOSXCUITFindBy(accessibility = "My Wallet\nCheck your SS Wallet balance")
    private WebElement myWallet;

    @AndroidFindBy(accessibility = "My Wallets")
    @iOSXCUITFindBy(accessibility = "My Wallets")
    private WebElement myWalletPage;

    @AndroidFindBy(accessibility = "Personal Shopper\n1-on-1 styling advice & curated recommendations")
    @iOSXCUITFindBy(accessibility = "Personal Shopper\n1-on-1 styling advice & curated recommendations")
    private WebElement personalShopper;

    @AndroidFindBy(accessibility = "Personal Shopper")
    @iOSXCUITFindBy(accessibility = "Personal Shopper")
    private WebElement personalShopperPage;



    public AccountPage(AppiumDriver driver) {
        super(driver);
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
    }

    public void clickOnAccount() throws InterruptedException {
        if (driver instanceof AndroidDriver) {
            return;
        }
        Thread.sleep(2000);
        waitForClickable(accountButton);
        safeClick(accountButton);
    }

    public void clickOnAccountButton() {
        if (driver instanceof IOSDriver) {
            return;
        }
        waitForVisibility(accountButton);
        click(accountButton);
    }

    public void clickOnMyProfileButton() {
        waitForVisibility(myProfile);
        click(myProfile);
    }

    public String getMyProfileText() {
        waitForVisibility(myProfilePage);
        return getAttribute(myProfilePage);
    }

    public void enterFirstName(String name) {
        waitForVisibility(firstName);
        click(firstName);
        sendKeys(firstName, name);
    }

    public String getFirstName() {
        waitForVisibility(firstName);
        return getAttribute(firstName);
    }

    public void enterLastName(String name) {
        waitForVisibility(lastName);
        click(lastName);
        sendKeys(lastName, name);
    }

    public String getLastName() {
        waitForVisibility(lastName);
        return getAttribute(lastName);
    }

    public void toggleGender() {
        closeKeyboardBeforeNextField();
        boolean isMaleSelected = genderMale.isSelected();

        if (isMaleSelected) {
            genderFemale.click();
        } else {
            genderMale.click();
        }
    }

    public void clickOnUpdateChanges() {
        waitForClickable(updateChanges);
        safeClick(updateChanges);
    }

    public void clickOnManageAddresses() {
        clickElementWithScroll(manageAddresses);
    }

    public void clickOnAddAddress() {
        waitForVisibility(addAddress);
        click(addAddress);
    }

    public void enterMobileNumber(String num) {
        waitForVisibility(mobileNumber);
        click(mobileNumber);
        sendKeys(mobileNumber, num);
    }

    public void enterPinCode(String pin) {
        scrollToElementAndFocus(pinCode);
        sendKeys(pinCode, pin);
    }

    public void enterAddress(String address) {
        scrollToElementAndFocus(addressBox);
        sendKeys(addressBox, address);
    }

    public void clickOnWork() {
        scrollToElementAndFocus(work);
    }
    public void clickOnSaveAddress() {
        waitForVisibility(addAddress2);
        click(addAddress2);
    }

    public void clickOnDEditAddress() {
        waitForVisibility(editAddress);
        click(editAddress);
    }

    public void clickOnSaveChanges() {
        waitForVisibility(saveChanges);
        click(saveChanges);
    }

    public void clickOnRemoveAddress() {
        waitForVisibility(removeAddress);
        click(removeAddress);
    }

    public void clickOnRemoveAddress2() {
        waitForVisibility(removeAddress2);
        click(removeAddress2);
    }

    public String getInvalidPinCode() {
        waitForVisibility(pinCodeInput);
        return getAttribute(pinCodeInput);
    }

    public void clickOnHelp() {
        waitForVisibility(help);
        clickElementWithScroll(help);
    }

    public String getHelpText() {
        waitForVisibility(helpPage);
        return getAttribute(helpPage);
    }

    public void clickOnMyWallet() {
        waitForVisibility(myWallet);
        clickElementWithScroll(myWallet);
    }

    public String getMyWalletText() {
        waitForVisibility(myWalletPage);
        return getAttribute(myWalletPage);
    }

    public void clickOnPersonalShopper() {
        waitForVisibility(personalShopper);
        clickElementWithScroll(personalShopper);
    }

    public String getPersonalShopperText() {
        waitForVisibility(personalShopperPage);
        return getAttribute(personalShopperPage);
    }
}