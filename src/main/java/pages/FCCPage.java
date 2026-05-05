//package pages;
//
//import io.appium.java_client.AppiumDriver;
//import io.appium.java_client.pagefactory.AndroidFindBy;
//import io.appium.java_client.pagefactory.AppiumFieldDecorator;
//import io.appium.java_client.pagefactory.iOSXCUITFindBy;
//import org.openqa.selenium.WebElement;
//import org.openqa.selenium.remote.RemoteWebDriver;
//import org.openqa.selenium.support.PageFactory;
//
//public class FCCPage extends BasePage {
//
//    @AndroidFindBy(accessibility = "Upgrade To SILVER EDGE")
//    @iOSXCUITFindBy(accessibility = "Upgrade To SILVER EDGE")
//    private WebElement upgradeFCC;
//
//    @AndroidFindBy(accessibility = "First Citizen Club")
//    @iOSXCUITFindBy(accessibility = "First Citizen Club")
//    private WebElement firstCitizenClubPage;
//
//    @AndroidFindBy(accessibility = "Silver Edge")
//    @iOSXCUITFindBy(accessibility = "Silver Edge")
//    private WebElement silverEdge;
//
//    @AndroidFindBy(accessibility = "All First Connect Benefits Applicable")
//    @iOSXCUITFindBy(accessibility = "All First Connect Benefits Applicable")
//    private WebElement silverEdgeBenefits;
//
//    @AndroidFindBy(accessibility = "Golden Glow")
//    @iOSXCUITFindBy(accessibility = "Golden Glow")
//    private WebElement goldenGlow;
//
//    @AndroidFindBy(accessibility = "All Siver Edge Benefits Applicable")
//    @iOSXCUITFindBy(accessibility = "All Siver Edge Benefits Applicable")
//    private WebElement goldenGlowBenefits;
//
//    @AndroidFindBy(accessibility = "Platinum Aura")
//    @iOSXCUITFindBy(accessibility = "Platinum Aura")
//    private WebElement platinumAura;
//
//    @AndroidFindBy(accessibility = "All Golden Glow Benefits Applicable")
//    @iOSXCUITFindBy(accessibility = "All Golden Glow Benefits Applicable")
//    private WebElement PlatinumAuraBenefits;
//
//    @AndroidFindBy(accessibility = "Gift Card/EGV")
//    @iOSXCUITFindBy(accessibility = "Gift Card/EGV")
//    private WebElement giftCardEGV;
//
//    @AndroidFindBy(xpath = "//android.view.View[contains(@content-desc,'Products')]")
//    @iOSXCUITFindBy(xpath = "//XCUIElementTypeOther[contains(@name,'Products')]")
//    private WebElement giftCardPage;
//
//    @AndroidFindBy(xpath = "(//android.view.View[contains(@content-desc,'SHOPPERS STOP GIFT VOUCHERS EGift')])[2]")
//    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeOther[contains(@name,'SHOPPERS STOP GIFT VOUCHERS EGift')])[2]")
//    private WebElement giftCardProduct;
//
//    @AndroidFindBy(xpath = "(//android.widget.EditText)[1]")
//    @iOSXCUITFindBy(accessibility = "First Name")
//    private WebElement giftCardFirstName;
//
//    @AndroidFindBy(xpath = "(//android.widget.EditText)[2]")
//    @iOSXCUITFindBy(accessibility = "Last Name")
//    private WebElement giftCardLastName;
//
//    @AndroidFindBy(xpath = "(//android.widget.EditText)[3]")
//    @iOSXCUITFindBy(accessibility = "Email")
//    private WebElement giftCardEmail;
//
//    @AndroidFindBy(xpath = "(//android.widget.EditText)[4]")
//    @iOSXCUITFindBy(accessibility = "Confirm Email")
//    private WebElement giftCardEmailConfirm;
//
//    @AndroidFindBy(accessibility = "PROCEED")
//    @iOSXCUITFindBy(accessibility = "PROCEED")
//    private WebElement proceedButton;
//
//    @AndroidFindBy(accessibility = "There are other products in your cart. Please remove them before adding an EGV.")
//    @iOSXCUITFindBy(accessibility = "There are other products in your cart. Please remove them before adding an EGV.")
//    private WebElement removeEGV;
//
//    @AndroidFindBy(accessibility = "Gift Card/EGV\nBuy Gift Cards for every occasion")
//    @iOSXCUITFindBy(accessibility = "Gift Card/EGV\nBuy Gift Cards for every occasion")
//    private WebElement giftCardBuyGift;
//
//
//    public FCCPage(AppiumDriver driver) {
//        super(driver);
//        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
//    }
//
//    public void clickOnFCC() {
//        waitForVisibility(upgradeFCC);
//        click(upgradeFCC);
//    }
//
//    public String clickOnFCCPage() {
//        waitForVisibility(firstCitizenClubPage);
//        return getAttribute(firstCitizenClubPage);
//    }
//
//    public void clickSilverEdge() {
//        waitForVisibility(silverEdge);
//        safeClick(silverEdge);
//    }
//
//    public String getSilverEdgeText() {
//        waitForVisibility(silverEdgeBenefits);
//        return getAttribute(silverEdgeBenefits);
//    }
//
//    public void clickGoldenGlow() {
//        waitForVisibility(goldenGlow);
//        safeClick(goldenGlow);
//    }
//
//    public String getGoldenGlowText() {
//        waitForVisibility(goldenGlowBenefits);
//        return getAttribute(goldenGlowBenefits);
//    }
//
//    public void clickPlatinumAura() {
//        waitForVisibility(platinumAura);
//        safeClick(platinumAura);
//    }
//
//    public String getPlatinumAuraText() {
//        waitForVisibility(PlatinumAuraBenefits);
//        return getAttribute(PlatinumAuraBenefits);
//    }
//
//    public void clickGiftCard() {
//        waitForVisibility(giftCardEGV);
//        safeClick(giftCardEGV);
//    }
//
//    public String getGiftCardText() {
//        waitForVisibility(giftCardPage);
//        return getAttribute(giftCardPage);
//    }
//
//    public void clickOnGiftCardProduct() {
//        waitForVisibility(giftCardProduct);
//        safeClick(giftCardProduct);
//    }
//
//    public void enterFirstNameForGift(String fName) {
//        waitForVisibility(giftCardFirstName);
//        sendKeys(giftCardFirstName, fName);
//    }
//
//    public void enterLastNameForGift(String lName) {
//        waitForVisibility(giftCardLastName);
//        sendKeys(giftCardLastName, lName);
//    }
//
//    public void enterEmail(String email) {
//        waitForVisibility(giftCardEmail);
//        sendKeys(giftCardEmail, email);
//    }
//
//    public void enterEmailConfirm(String email) {
//        waitForVisibility(giftCardEmailConfirm);
//        sendKeys(giftCardEmailConfirm, email);
//    }
//
//    public void clickProceed() {
//        waitForVisibility(proceedButton);
//        safeClick(proceedButton);
//    }
//
//    public String getProceedText() {
//        waitForVisibility(removeEGV);
//        return getAttribute(removeEGV);
//    }
//
//    public void clickEGV() {
//        waitForVisibility(giftCardBuyGift);
//        clickElementWithScroll(giftCardBuyGift);
//    }
//}
