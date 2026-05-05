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
//public class CheckoutPage extends BasePage{
//
//    @AndroidFindBy(accessibility = "Place Order")
//    @iOSXCUITFindBy(accessibility = "Place Order")
//    private WebElement placeOrder;
//
//    @AndroidFindBy(accessibility = "DELIVERY & PICKUP OPTIONS")
//    @iOSXCUITFindBy(accessibility = "DELIVERY & PICKUP OPTIONS")
//    private WebElement deliveryOption;
//
//    @AndroidFindBy(accessibility = "Change")
//    @iOSXCUITFindBy(accessibility = "Change")
//    private WebElement change;
//
//    @AndroidFindBy(accessibility = "Add New Address")
//    @iOSXCUITFindBy(accessibility = "Add New Address")
//    private WebElement addNewAddress;
//
//    @AndroidFindBy(accessibility = "DELIVERY ESTIMATE")
//    @iOSXCUITFindBy(accessibility = "DELIVERY ESTIMATE")
//    private WebElement deliveryEstimate;
//
//    @AndroidFindBy(xpath = "//android.widget.ImageView[contains(@content-desc,'Estimated Delivery:')]")
//    @iOSXCUITFindBy(xpath = "//XCUIElementTypeImage[contains(@name,'Estimated Delivery:')]")
//    private WebElement estimatedDelivery;
//
//    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Total Payable Amount']")
//    @iOSXCUITFindBy(accessibility = "Total Payable Amount")
//    private WebElement paymentPage;
//
//    @AndroidFindBy(xpath = "//android.widget.TextView[@text='View Details']")
//    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@label='View Details']")
//    private WebElement viewDetails;
//
//    @AndroidFindBy(xpath = "(//android.widget.LinearLayout[@content-desc=\"clk_select\"])[7]/android.widget.LinearLayout/android.widget.LinearLayout")
//    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeOther[@name=\"clk_select\"])[9]/XCUIElementTypeOther/XCUIElementTypeOther")
//    private WebElement phonePe;
//
//    @AndroidFindBy(xpath = "//android.widget.TextView[@text='PROCEED TO PAY']")
//    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@label='PROCEED TO PAY']")
//    private WebElement proceedToPay;
//
//    public CheckoutPage(AppiumDriver driver) {
//        super(driver);
//        PageFactory.initElements(new AppiumFieldDecorator(driver),this);
//    }
//
//
//    public void clickPlaceOrder() {
//        waitForVisibility(placeOrder);
//        click(placeOrder);
//    }
//
//    public String getDeliveryOption() {
//        waitForVisibility(deliveryOption);
//        return getAttribute(deliveryOption);
//    }
//
//    public void clickChange() {
//        waitForVisibility(change);
//        safeClick(change);
//    }
//
//    public void clickAddNewAddress() {
//        waitForVisibility(addNewAddress);
//        safeClick(addNewAddress);
//    }
//
//    public String getEstimatedDelivery() {
//        scrollToElementAndFocus(deliveryEstimate);
//        return getAttribute(estimatedDelivery);
//    }
//
//    public String getPaymentPage() {
//        waitForVisibility(paymentPage);
//        return getAttribute(paymentPage);
//    }
//
//    public void clickViewDetails() {
//        waitForVisibility(viewDetails);
//        safeClick(viewDetails);
//    }
//
//    public  void clickPhonePe() {
//        waitForVisibility(phonePe);
//        safeClick(phonePe);
//    }
//
//    public void clickProceedToPay() {
//        waitForVisibility(proceedToPay);
//        safeClick(proceedToPay);
//    }
//}
