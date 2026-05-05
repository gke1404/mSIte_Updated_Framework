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
//public class OffersPage extends BasePage{
//
//    @AndroidFindBy(accessibility = "Offers, Tab 4 of 5")
//    @iOSXCUITFindBy(accessibility = "Offers")
//    private WebElement offersTab;
//
//    @AndroidFindBy(accessibility = "Bargains Store")
//    @iOSXCUITFindBy(accessibility = "Bargains Store")
//    private WebElement offersPage;
//
//    @AndroidFindBy(xpath = "(//android.widget.ImageView[contains(@content-desc,'View All Products')])[1]")
//    @iOSXCUITFindBy(xpath = "//XCUIElementTypeImage[contains(@name,'View All Products')]")
//    private WebElement viewAllProducts;
//
//    @AndroidFindBy(accessibility = "Glam Treats For You")
//    @iOSXCUITFindBy(accessibility = "Glam Treats For You")
//    private WebElement glamTreats;
//
//    @AndroidFindBy(xpath = "//android.view.View[@content-desc=\"Everything on Flat Discount\"]/android.view.View/android.view.View/android.widget.ImageView[1]")
//    @iOSXCUITFindBy(xpath = "//XCUIElementTypeWindow/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther[2]/XCUIElementTypeOther[2]/XCUIElementTypeOther[2]/XCUIElementTypeOther[2]/XCUIElementTypeOther[2]/XCUIElementTypeOther[3]/XCUIElementTypeOther[2]/XCUIElementTypeOther[3]/XCUIElementTypeOther[2]/XCUIElementTypeOther[5]/XCUIElementTypeOther[2]/XCUIElementTypeOther[2]/XCUIElementTypeImage[1]")
//    private WebElement flatDiscountOne;
//
//    @AndroidFindBy(xpath = "//android.view.View[@content-desc=\"Everything on Flat Discount\"]/android.view.View/android.view.View/android.widget.ImageView[2]")
//    @iOSXCUITFindBy(xpath = "//XCUIElementTypeWindow/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther[2]/XCUIElementTypeOther[2]/XCUIElementTypeOther[2]/XCUIElementTypeOther[2]/XCUIElementTypeOther[2]/XCUIElementTypeOther[3]/XCUIElementTypeOther[2]/XCUIElementTypeOther[3]/XCUIElementTypeOther[2]/XCUIElementTypeOther[5]/XCUIElementTypeOther[2]/XCUIElementTypeOther[2]/XCUIElementTypeImage[2]")
//    private WebElement flatDiscountTwo;
//
//    @AndroidFindBy(xpath = "//android.view.View[@content-desc=\"Everything on Flat Discount\"]/android.view.View/android.view.View/android.widget.ImageView[3]")
//    @iOSXCUITFindBy(xpath = "//XCUIElementTypeWindow/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther[2]/XCUIElementTypeOther[2]/XCUIElementTypeOther[2]/XCUIElementTypeOther[2]/XCUIElementTypeOther[2]/XCUIElementTypeOther[3]/XCUIElementTypeOther[2]/XCUIElementTypeOther[3]/XCUIElementTypeOther[2]/XCUIElementTypeOther[5]/XCUIElementTypeOther[2]/XCUIElementTypeOther[2]/XCUIElementTypeImage[3]")
//    private WebElement flatDiscountThree;
//
//    @AndroidFindBy(xpath = "//android.view.View[@content-desc=\"Everything on Flat Discount\"]/android.view.View/android.view.View/android.widget.ImageView[4]")
//    @iOSXCUITFindBy(xpath = "//XCUIElementTypeWindow/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther[2]/XCUIElementTypeOther[2]/XCUIElementTypeOther[2]/XCUIElementTypeOther[2]/XCUIElementTypeOther[2]/XCUIElementTypeOther[3]/XCUIElementTypeOther[2]/XCUIElementTypeOther[3]/XCUIElementTypeOther[2]/XCUIElementTypeOther[5]/XCUIElementTypeOther[2]/XCUIElementTypeOther[2]/XCUIElementTypeImage[4]")
//    private WebElement flatDiscountFour;
//
//    @AndroidFindBy(xpath = "//android.view.View[@content-desc=\"Everything on Flat Discount\"]/android.view.View/android.view.View/android.widget.ImageView[5]")
//    @iOSXCUITFindBy(xpath = "//XCUIElementTypeWindow/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther[2]/XCUIElementTypeOther[2]/XCUIElementTypeOther[2]/XCUIElementTypeOther[2]/XCUIElementTypeOther[2]/XCUIElementTypeOther[3]/XCUIElementTypeOther[2]/XCUIElementTypeOther[3]/XCUIElementTypeOther[2]/XCUIElementTypeOther[5]/XCUIElementTypeOther[2]/XCUIElementTypeOther[2]/XCUIElementTypeImage[5]")
//    private WebElement flatDiscountFive;
//
//    @AndroidFindBy(xpath = "//android.view.View[@content-desc=\"Everything on Flat Discount\"]/android.view.View/android.view.View/android.widget.ImageView[6]")
//    @iOSXCUITFindBy(xpath = "//XCUIElementTypeWindow/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther[2]/XCUIElementTypeOther[2]/XCUIElementTypeOther[2]/XCUIElementTypeOther[2]/XCUIElementTypeOther[2]/XCUIElementTypeOther[3]/XCUIElementTypeOther[2]/XCUIElementTypeOther[3]/XCUIElementTypeOther[2]/XCUIElementTypeOther[5]/XCUIElementTypeOther[2]/XCUIElementTypeOther[2]/XCUIElementTypeImage[6]")
//    private WebElement flatDiscountSix;
//
//    @AndroidFindBy(accessibility = "Grab the Best Bargains")
//    @iOSXCUITFindBy(accessibility = "Grab the Best Bargains")
//    private WebElement grabTheBestBargains;
//
//    @AndroidFindBy(xpath = "//android.view.View[@content-desc=\"The Budget Store\"]/android.view.View/android.view.View/android.widget.ImageView[1]")
//    @iOSXCUITFindBy(xpath = "//XCUIElementTypeWindow/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther[2]/XCUIElementTypeOther[2]/XCUIElementTypeOther[2]/XCUIElementTypeOther[2]/XCUIElementTypeOther[2]/XCUIElementTypeOther[3]/XCUIElementTypeOther[2]/XCUIElementTypeOther[3]/XCUIElementTypeOther[2]/XCUIElementTypeOther[3]/XCUIElementTypeOther[2]/XCUIElementTypeOther[2]/XCUIElementTypeImage[1]")
//    private WebElement budgetStoreFirst;
//
//    @AndroidFindBy(xpath = "//android.view.View[@content-desc=\"The Budget Store\"]/android.view.View/android.view.View/android.widget.ImageView[2]")
//    @iOSXCUITFindBy(xpath = "//XCUIElementTypeWindow/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther[2]/XCUIElementTypeOther[2]/XCUIElementTypeOther[2]/XCUIElementTypeOther[2]/XCUIElementTypeOther[2]/XCUIElementTypeOther[3]/XCUIElementTypeOther[2]/XCUIElementTypeOther[3]/XCUIElementTypeOther[2]/XCUIElementTypeOther[3]/XCUIElementTypeOther[2]/XCUIElementTypeOther[2]/XCUIElementTypeImage[2]")
//    private WebElement budgetStoreSecond;
//
//    @AndroidFindBy(xpath = "//android.view.View[@content-desc=\"The Budget Store\"]/android.view.View/android.view.View/android.widget.ImageView[3]")
//    @iOSXCUITFindBy(xpath = "//XCUIElementTypeWindow/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther[2]/XCUIElementTypeOther[2]/XCUIElementTypeOther[2]/XCUIElementTypeOther[2]/XCUIElementTypeOther[2]/XCUIElementTypeOther[3]/XCUIElementTypeOther[2]/XCUIElementTypeOther[3]/XCUIElementTypeOther[2]/XCUIElementTypeOther[3]/XCUIElementTypeOther[2]/XCUIElementTypeOther[2]/XCUIElementTypeImage[3]")
//    private WebElement budgetStoreThird;
//
//    @AndroidFindBy(xpath = "//android.view.View[@content-desc=\"The Budget Store\"]/android.view.View/android.view.View/android.widget.ImageView[4]")
//    @iOSXCUITFindBy(xpath = "//XCUIElementTypeWindow/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther[2]/XCUIElementTypeOther[2]/XCUIElementTypeOther[2]/XCUIElementTypeOther[2]/XCUIElementTypeOther[2]/XCUIElementTypeOther[3]/XCUIElementTypeOther[2]/XCUIElementTypeOther[3]/XCUIElementTypeOther[2]/XCUIElementTypeOther[3]/XCUIElementTypeOther[2]/XCUIElementTypeOther[2]/XCUIElementTypeImage[4]")
//    private WebElement budgetStoreFourth;
//
//    @AndroidFindBy(xpath = "//android.view.View[@content-desc=\"The Budget Store\"]/android.view.View/android.view.View/android.widget.ImageView[5]")
//    @iOSXCUITFindBy(xpath = "//XCUIElementTypeWindow/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther[2]/XCUIElementTypeOther[2]/XCUIElementTypeOther[2]/XCUIElementTypeOther[2]/XCUIElementTypeOther[2]/XCUIElementTypeOther[3]/XCUIElementTypeOther[2]/XCUIElementTypeOther[3]/XCUIElementTypeOther[2]/XCUIElementTypeOther[3]/XCUIElementTypeOther[2]/XCUIElementTypeOther[2]/XCUIElementTypeImage[5]")
//    private WebElement budgetStoreFifth;
//
//    @AndroidFindBy(xpath = "//android.view.View[@content-desc=\"The Budget Store\"]/android.view.View/android.view.View/android.widget.ImageView[6]")
//    @iOSXCUITFindBy(xpath = "//XCUIElementTypeWindow/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther[2]/XCUIElementTypeOther[2]/XCUIElementTypeOther[2]/XCUIElementTypeOther[2]/XCUIElementTypeOther[2]/XCUIElementTypeOther[3]/XCUIElementTypeOther[2]/XCUIElementTypeOther[3]/XCUIElementTypeOther[2]/XCUIElementTypeOther[3]/XCUIElementTypeOther[2]/XCUIElementTypeOther[2]/XCUIElementTypeImage[6]")
//    private WebElement budgetStoreSixth;
//
//    @AndroidFindBy(xpath = "//android.view.View[@content-desc=\"The Budget Store\"]/android.view.View/android.view.View/android.widget.ImageView[7]")
//    @iOSXCUITFindBy(xpath = "//XCUIElementTypeWindow/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther[2]/XCUIElementTypeOther[2]/XCUIElementTypeOther[2]/XCUIElementTypeOther[2]/XCUIElementTypeOther[2]/XCUIElementTypeOther[3]/XCUIElementTypeOther[2]/XCUIElementTypeOther[3]/XCUIElementTypeOther[2]/XCUIElementTypeOther[3]/XCUIElementTypeOther[2]/XCUIElementTypeOther[2]/XCUIElementTypeImage[7]")
//    private WebElement budgetStoreSeventh;
//
//    @AndroidFindBy(xpath = "//android.view.View[@content-desc=\"The Budget Store\"]/android.view.View/android.view.View/android.widget.ImageView[8]")
//    @iOSXCUITFindBy(xpath = "//XCUIElementTypeWindow/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther[2]/XCUIElementTypeOther[2]/XCUIElementTypeOther[2]/XCUIElementTypeOther[2]/XCUIElementTypeOther[2]/XCUIElementTypeOther[3]/XCUIElementTypeOther[2]/XCUIElementTypeOther[3]/XCUIElementTypeOther[2]/XCUIElementTypeOther[3]/XCUIElementTypeOther[2]/XCUIElementTypeOther[2]/XCUIElementTypeImage[8]")
//    private WebElement budgetStoreEighth;
//
//    @AndroidFindBy(xpath = "//android.view.View[@content-desc=\"The Budget Store\"]/android.view.View/android.view.View/android.widget.ImageView[9]")
//    @iOSXCUITFindBy(xpath = "//XCUIElementTypeWindow/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther[2]/XCUIElementTypeOther[2]/XCUIElementTypeOther[2]/XCUIElementTypeOther[2]/XCUIElementTypeOther[2]/XCUIElementTypeOther[3]/XCUIElementTypeOther[2]/XCUIElementTypeOther[3]/XCUIElementTypeOther[2]/XCUIElementTypeOther[3]/XCUIElementTypeOther[2]/XCUIElementTypeOther[2]/XCUIElementTypeImage[9]")
//    private WebElement budgetStoreNinth;
//
//
//    public OffersPage(AppiumDriver driver) {
//        super(driver);
//        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
//    }
//
//
//    public void clickOffersTab() {
//       waitForVisibility(offersTab);
//       click(offersTab);
//    }
//
//    public String getOffersPageText() {
//        waitForVisibility(offersPage);
//        return getAttribute(offersPage);
//    }
//
//    public void clickViewAllProducts() {
//        waitForVisibility(viewAllProducts);
//        safeClick(viewAllProducts);
//    }
//
//    public void scrollToGlamTreats() {
//        scrollToElement(glamTreats);
//    }
//
//    public void clickFlatDiscountOne() {
//        scrollToGlamTreats();
//        waitForVisibility(flatDiscountOne);
//        safeClick(flatDiscountOne);
//    }
//
//    public void clickFlatDiscountTwo() {
//        scrollToGlamTreats();
//        waitForVisibility(flatDiscountTwo);
//        safeClick(flatDiscountTwo);
//    }
//
//    public void clickFlatDiscountThree() {
//        scrollToGlamTreats();
//        waitForVisibility(flatDiscountThree);
//        safeClick(flatDiscountThree);
//    }
//
//    public void clickFlatDiscountFour() {
//        scrollToGlamTreats();
//        waitForVisibility(flatDiscountFour);
//        safeClick(flatDiscountFour);
//    }
//
//    public void clickFlatDiscountFive() {
//        scrollToGlamTreats();
//        waitForVisibility(flatDiscountFive);
//        safeClick(flatDiscountFive);
//    }
//
//    public void clickFlatDiscountSix() {
//        scrollToGlamTreats();
//        waitForVisibility(flatDiscountSix);
//        safeClick(flatDiscountSix);
//    }
//
//    public void scrollAndClickGrabTheBestBargains() {
//        scrollToElement(grabTheBestBargains);
//    }
//
//    public void clickBudgetStoreFirst() {
//        scrollAndClickGrabTheBestBargains();
//        waitForVisibility(budgetStoreFirst);
//        safeClick(budgetStoreFirst);
//    }
//
//    public void clickBudgetStoreSecond() {
//        scrollAndClickGrabTheBestBargains();
//        waitForVisibility(budgetStoreSecond);
//        safeClick(budgetStoreSecond);
//    }
//
//    public void clickBudgetStoreThird() {
//        scrollAndClickGrabTheBestBargains();
//        waitForVisibility(budgetStoreThird);
//        safeClick(budgetStoreThird);
//    }
//
//    public void clickBudgetStoreFourth() {
//        scrollAndClickGrabTheBestBargains();
//        waitForVisibility(budgetStoreFourth);
//        safeClick(budgetStoreFourth);
//    }
//
//    public void clickBudgetStoreFifth() {
//        scrollAndClickGrabTheBestBargains();
//        waitForVisibility(budgetStoreFifth);
//        safeClick(budgetStoreFifth);
//    }
//
//    public void clickBudgetStoreSixth() {
//        scrollAndClickGrabTheBestBargains();
//        waitForVisibility(budgetStoreSixth);
//        safeClick(budgetStoreSixth);
//    }
//
//    public void clickBudgetStoreSeventh() {
//        scrollAndClickGrabTheBestBargains();
//        waitForVisibility(budgetStoreSeventh);
//        safeClick(budgetStoreSeventh);
//    }
//
//    public void clickBudgetStoreEighth() {
//        scrollAndClickGrabTheBestBargains();
//        waitForVisibility(budgetStoreEighth);
//        safeClick(budgetStoreEighth);
//    }
//
//    public void clickBudgetStoreNinth() {
//        scrollAndClickGrabTheBestBargains();
//        waitForVisibility(budgetStoreNinth);
//        safeClick(budgetStoreNinth);
//    }
//}
