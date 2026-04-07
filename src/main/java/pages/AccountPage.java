package pages;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.ios.IOSDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

public class AccountPage extends BasePage {

    @AndroidFindBy(accessibility = "Account, Tab 5 of 5")
    private WebElement accountButton;
    @AndroidFindBy(xpath = "//android.widget.ImageView[contains(@content-desc,'Profile')]")
    private WebElement myProfile;
    @AndroidFindBy(xpath = "//android.view.View[contains(@content-desc,'My Profile')]")
    private WebElement myProfilePage;
    @AndroidFindBy(xpath = "//android.widget.ImageView[@content-desc='Profile Manage your profile details']")
    private WebElement accountNavigation;
    @AndroidFindBy(xpath = "(//android.widget.EditText)[1]")
    private WebElement firstName;
    @AndroidFindBy(xpath = "(//android.widget.EditText)[2]")
    private WebElement lastName;
    @AndroidFindBy(accessibility = "Male")
    private WebElement genderMale;
    @AndroidFindBy(accessibility = "Female")
    private WebElement genderFemale;
    @AndroidFindBy(xpath = "(//android.widget.EditText)[3]")
    private WebElement mobileNumber;
    @AndroidFindBy(xpath = "//android.widget.ImageView[contains(@content-desc,'Manage Addresses')]")
    private WebElement manageAddresses;
    @AndroidFindBy(accessibility = "Add Address")
    private WebElement addAddress;
    @AndroidFindBy(xpath = "(//android.widget.EditText)[4]")
    private WebElement pinCode;
    @AndroidFindBy(xpath = "(//android.widget.EditText)[5]")
    private WebElement addressBox;
    @AndroidFindBy(accessibility = "Work")
    private WebElement work;
    @AndroidFindBy(xpath = "(//android.view.View[@content-desc='Add Address'])[2]")
    private WebElement addAddress2;
    @AndroidFindBy(xpath = "(//android.widget.ImageView[@content-desc='Edit'])[2]")
    private WebElement editAddress;
    @AndroidFindBy(accessibility = "Save changes")
    private WebElement saveChanges;
    @AndroidFindBy(xpath = "(//android.widget.ImageView[@content-desc='Remove'])[2]")
    private WebElement removeAddress;
    @AndroidFindBy(accessibility = "Remove Address")
    private WebElement removeAddress2;
    @AndroidFindBy(accessibility = "Upgrade To SILVER EDGE")
    private WebElement upgradeFCC;
    @AndroidFindBy(accessibility = "First Citizen Club")
    private WebElement firstCitizenClubPage;
    @AndroidFindBy(accessibility = "*Please enter a valid pincode")
    private WebElement pinCodeInput;



    public AccountPage(AppiumDriver driver) {
        super(driver);
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
    }

    public void clickOnAccount() {
        if (driver instanceof AndroidDriver) {
            return;
        }
        waitForVisibility(accountButton);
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
        return myProfilePage.getAttribute("content-desc");
    }

    public void enterFirstName(String name) {
        waitForVisibility(firstName);
        click(firstName);
        sendKeys(firstName, name);
    }

    public String getFirstName() {
        waitForVisibility(firstName);
        return firstName.getAttribute("content-desc");
    }

    public void enterLastName(String name) {
        waitForVisibility(lastName);
        click(lastName);
        sendKeys(lastName, name);
    }

    public String getLastName() {
        waitForVisibility(lastName);
        return lastName.getAttribute("content-desc");
    }

    public void toggleGender() {
        driver.navigate().back();
        boolean isMaleSelected = genderMale.isSelected();

        if (isMaleSelected) {
            genderFemale.click();
        } else {
            genderMale.click();
        }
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
        driver.navigate().back();
        waitForVisibility(pinCode);
        click(pinCode);
        sendKeys(pinCode, pin);
    }

    public void enterAddress(String address) {
        driver.navigate().back();
        waitForVisibility(addressBox);
        click(addressBox);
        sendKeys(lastName, address);
    }

    public void clickOnWork() {
        driver.navigate().back();
        waitForVisibility(work);
        click(work);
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

    public void clickOnFCC() {
        waitForVisibility(upgradeFCC);
        click(upgradeFCC);
    }

    public String clickOnFCCPage() {
        return firstCitizenClubPage.getAttribute("content-desc");
    }

    public String getInvalidPinCode() {
        waitForVisibility(pinCodeInput);
        return pinCodeInput.getAttribute("content-desc");
    }
}
