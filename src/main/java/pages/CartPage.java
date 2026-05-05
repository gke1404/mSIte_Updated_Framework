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
//import java.util.regex.Matcher;
//import java.util.regex.Pattern;
//
//public class CartPage extends BasePage {
//
//    @AndroidFindBy(xpath = "(//android.view.View//android.widget.ImageView[4])[1]")
//    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeOther//XCUIElementTypeImage)[4]")
//    private WebElement cartIcon;
//
//    @AndroidFindBy(xpath = "(//android.view.View[@content-desc='Bag'])[1]")
//    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeStaticText[@name='Bag'])[1]")
//    private WebElement cartPage;
//
//    @AndroidFindBy(xpath = "(//android.view.View//android.view.View//android.widget.ImageView)[8]")
//    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeOther//XCUIElementTypeImage)[8]")
//    private WebElement removeProduct;
//
//    @AndroidFindBy(accessibility = "REMOVE")
//    @iOSXCUITFindBy(accessibility = "REMOVE")
//    private WebElement removeButton;
//
//    @AndroidFindBy(accessibility = "Product has been Removed")
//    @iOSXCUITFindBy(accessibility = "Product has been Removed")
//    private WebElement removeProductText;
//
//    @AndroidFindBy(accessibility = "Move To Wishlist")
//    @iOSXCUITFindBy(accessibility = "Move To Wishlist")
//    private WebElement moveToWishlist;
//
//    @AndroidFindBy(accessibility = "Product removed from your bag and added to your wishlist")
//    @iOSXCUITFindBy(accessibility = "Product removed from your bag and added to your wishlist")
//    private WebElement removeFromWishlistText;
//
//    @AndroidFindBy(accessibility = "All Coupons")
//    @iOSXCUITFindBy(accessibility = "All Coupons")
//    private WebElement allCoupons;
//
//    @AndroidFindBy(accessibility = "Coupons")
//    @iOSXCUITFindBy(accessibility = "Coupons")
//    private WebElement coupons;
//
//    @AndroidFindBy(xpath = "(//android.view.View[@content-desc='Apply'])[2]")
//    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeStaticText[contains(@name,'Apply')])[3]")
//    private WebElement applyButton;
//
//    @AndroidFindBy(accessibility = "Please enter a valid Coupon Code!")
//    @iOSXCUITFindBy(accessibility = "Please enter a valid Coupon Code!")
//    private WebElement couponCodeInput;
//
//    @AndroidFindBy(xpath = "//android.view.View[contains(@content-desc,'₹')]")
//    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'₹')]")
//    private WebElement totalPrice;
//
//    @AndroidFindBy(accessibility = "View Details")
//    @iOSXCUITFindBy(accessibility = "View Details")
//    private WebElement viewDetails;
//
//    @AndroidFindBy(xpath = "//android.widget.ImageView[contains(@content-desc,'PRICE DETAILS')]")
//    @iOSXCUITFindBy(xpath = "//XCUIElementTypeImage[contains(@name,'PRICE DETAILS')]")
//    private WebElement priceDetails;
//
//
//    public CartPage(AppiumDriver driver) {
//        super(driver);
//        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
//    }
//
//    public void clickCartButton() {
//        waitForVisibility(cartIcon);
//        click(cartIcon);
//    }
//
//    public String getCartPageTitle() {
//        waitForVisibility(cartPage);
//        return getAttribute(cartPage);
//    }
//
//    public void clickOnRemoveButton() {
//        waitForVisibility(removeProduct);
//        safeClick(removeProduct);
//    }
//
//    public  void clickOnRemoveButtonOnRemove() {
//        waitForVisibility(removeButton);
//        safeClick(removeButton);
//    }
//
//    public String getRemoveButtonText() {
//        waitForVisibility(removeProductText);
//        return getAttribute(removeProductText);
//    }
//
//    public void clickOnMoveToWishlistButton() {
//        waitForVisibility(moveToWishlist);
//        safeClick(moveToWishlist);
//    }
//
//    public String getMoveToWishlistText() {
//        waitForVisibility(removeFromWishlistText);
//        return getAttribute(removeFromWishlistText);
//    }
//
//    public void clickAllCoupon() {
//        scrollToElementAndFocus(allCoupons);
//    }
//
//    public String getAllCouponsText() {
//        waitForVisibility(coupons);
//        return getAttribute(coupons);
//    }
//
//    public void clickOnApplyButton() {
//        waitForVisibility(applyButton);
//        safeClick(applyButton);
//    }
//
//    public String getInvalidCouponText() {
//        waitForVisibility(couponCodeInput);
//        return getAttribute(couponCodeInput);
//    }
//
//    public String getTotalPriceText() {
//        waitForVisibility(totalPrice);
//        return getAttribute(totalPrice);
//    }
//
//    public void clickOnViewDetailsButton() {
//        waitForVisibility(viewDetails);
//        safeClick(viewDetails);
//    }
//
//    public void printPriceDetails() {
//
//        waitForVisibility(priceDetails);
//        String data = getAttribute(priceDetails);
//
//        Pattern pattern = Pattern.compile("₹\\d+\\.\\d+");
//        Matcher matcher = pattern.matcher(data);
//
//        int i = 0;
//        String[] labels = {"Total MRP", "Discount", "Delivery Fee", "Total Payable"};
//
//        while (matcher.find() && i < labels.length) {
//            System.out.println(labels[i] + ": " + matcher.group());
//            i++;
//        }
//    }
//}
//
