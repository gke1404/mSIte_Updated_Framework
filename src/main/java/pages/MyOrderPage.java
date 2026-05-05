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
//public class MyOrderPage extends BasePage {
//
//    @AndroidFindBy(accessibility = "My Orders")
//    @iOSXCUITFindBy(accessibility = "My Orders")
//    private WebElement myOrders;
//
//    @AndroidFindBy(accessibility = "In-Store")
//    @iOSXCUITFindBy(accessibility = "In-Store")
//    private WebElement inStore;
//
//    @AndroidFindBy(accessibility = "No recent orders\nLooks like your bag is empty. Fill it with things that make you feel stylish.")
//    @iOSXCUITFindBy(accessibility = "No recent orders\nLooks like your bag is empty. Fill it with things that make you feel stylish.")
//    private WebElement noRecentOrders;
//
//    @AndroidFindBy(accessibility = "GET SHOPPING")
//    @iOSXCUITFindBy(accessibility = "GET SHOPPING")
//    private WebElement shopping;
//
//    public MyOrderPage(AppiumDriver driver) {
//        super(driver);
//        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
//    }
//
//    public void clickMyOrders() {
//        waitForVisibility(myOrders);
//        safeClick(myOrders);
//    }
//
//    public String getMyOrdersText() {
//        waitForVisibility(myOrders);
//        return getAttribute(myOrders);
//    }
//
//    public void clickInStore() {
//        waitForVisibility(inStore);
//        safeClick(inStore);
//    }
//
//    public String getInStoreText() {
//        waitForVisibility(noRecentOrders);
//        return getAttribute(noRecentOrders);
//    }
//
//    public void clickShopping() {
//        waitForVisibility(shopping);
//        safeClick(shopping);
//    }
//}
