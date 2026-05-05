//package pages;
//
//import io.appium.java_client.AppiumDriver;
//import io.appium.java_client.pagefactory.AndroidFindBy;
//import io.appium.java_client.pagefactory.AppiumFieldDecorator;
//import io.appium.java_client.pagefactory.iOSXCUITFindBy;
//import org.openqa.selenium.NoSuchElementException;
//import org.openqa.selenium.WebElement;
//import org.openqa.selenium.remote.RemoteWebDriver;
//import org.openqa.selenium.support.PageFactory;
//
//public class ProductDetailsPage extends BasePage {
//
//    @AndroidFindBy(accessibility = "DELIVERY DETAILS")
//    @iOSXCUITFindBy(accessibility = "DELIVERY DETAILS")
//    private WebElement deliveryDetails;
//
//    @AndroidFindBy(accessibility = "OFFERS")
//    @iOSXCUITFindBy(accessibility = "OFFERS")
//    private WebElement offers;
//
//    @AndroidFindBy(accessibility = "PRODUCT HIGHLIGHTS")
//    @iOSXCUITFindBy(accessibility = "PRODUCT HIGHLIGHTS")
//    private WebElement highlights;
//
//    @AndroidFindBy(accessibility = "Similar Products")
//    @iOSXCUITFindBy(accessibility = "Similar Products")
//    private WebElement similarProducts;
//
//    @AndroidFindBy(accessibility = "Recommended for You!")
//    @iOSXCUITFindBy(accessibility = "Recommended for You!")
//    private WebElement recommendedForYou;
//
//    @AndroidFindBy(xpath = "(//android.widget.EditText)[1]")
//    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeOther//XCUIElementTypeTextField)[1]")
//    private WebElement pinCodeBox;
//
//    @AndroidFindBy(accessibility = "Check")
//    @iOSXCUITFindBy(accessibility = "Check")
//    private WebElement check;
//
//    @AndroidFindBy(accessibility = "ADDITIONAL DETAILS")
//    @iOSXCUITFindBy(accessibility = "ADDITIONAL DETAILS")
//    private WebElement additionalDetails;
//
//    @AndroidFindBy(accessibility = "Please select the size variant")
//    @iOSXCUITFindBy(accessibility = "Please select the size variant")
//    private WebElement sizeVariantSelectMessage;
//
//    @AndroidFindBy(accessibility = "Please enter a valid pincode")
//    @iOSXCUITFindBy(accessibility = "Please enter a valid pincode")
//    private WebElement pinCodeInput;
//
//    @AndroidFindBy(xpath = "//android.widget.ImageView[contains(@content-desc,'Estimated Delivery by')]")
//    @iOSXCUITFindBy(xpath = "//XCUIElementTypeImage[contains(@name,'Estimated Delivery by')]")
//    private WebElement estimatedDeliveryBy;
//
//    @AndroidFindBy(accessibility = "Add To Bag")
//    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='Add To Bag']")
//    private WebElement addToBag;
//
//    @AndroidFindBy(accessibility = "Go To Bag")
//    @iOSXCUITFindBy(accessibility = "Go To Bag")
//    private WebElement goToBag;
//
//    @AndroidFindBy(xpath = "(//android.view.View//android.widget.ImageView)[12]")
//    private WebElement wishlist;
//
//
//    public ProductDetailsPage(AppiumDriver driver) {
//        super(driver);
//        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
//    }
//
//    public String getProductName() {
//        try {
//            waitForVisibility(deliveryDetails);
//        } catch (Exception e) {
//            scroll("DOWN");
//            waitForVisibility(deliveryDetails);
//        }
//        return getAttribute(deliveryDetails);
//    }
//
//    public String getOffersText() {
//        waitForVisibility(offers);
//        return getAttribute(offers);
//    }
//
//    public String getProductHighlightsText() {
//        try {
//            waitForVisibility(highlights);
//        } catch (Exception e) {
//            scroll("DOWN");
//            waitForVisibility(highlights);
//        }
//        return getAttribute(highlights);
//    }
//
//    public String getSimilarProductsText() {
//        for (int i = 0; i < 5; i++) {
//            try {
//                waitForVisibility(similarProducts);
//                return getAttribute(similarProducts);
//            } catch (Exception e) {
//                scroll("DOWN");
//            }
//        }
//        throw new NoSuchElementException("Similar Products element not found after scrolling");
//    }
//
//    public String getRecommendedProductsText() {
//        for (int i = 0; i < 5; i++) {
//            try {
//                waitForVisibility(recommendedForYou);
//                return getAttribute( recommendedForYou);
//            } catch (Exception e) {
//                scroll("DOWN");
//            }
//        }
//        throw new NoSuchElementException("Recommend for you Products element not found after scrolling");
//    }
//
//    public void enterPinCode(String pinCode) {
//        int maxScrolls = 3;
//        boolean elementFound = false;
//
//        for (int i = 0; i <= maxScrolls; i++) {
//            try {
//                if (additionalDetails.isDisplayed()) {
//                    safeClick(pinCodeBox);
//                    sendKeys(pinCodeBox, pinCode);
//                    elementFound = true;
//                    break;
//                }
//            } catch (Exception e) {}
//
//            if (!elementFound && i < maxScrolls) {
//                scroll("DOWN");
//            }
//        }
//        if (!elementFound) {
//            throw new RuntimeException("Pin code box not found after " + maxScrolls + " scrolls");
//        }
//    }
//
//    public void clickOnCheck() {
//        waitForVisibility(check);
//        safeClick(check);
//    }
//
//    public String getSelectSizeErrorMessage() {
//       waitForVisibility(sizeVariantSelectMessage);
//       return getAttribute(sizeVariantSelectMessage);
//    }
//
//    public String getSelectInvalidErrorMessage() {
//        waitForVisibility(pinCodeInput);
//        return getAttribute(pinCodeInput);
//    }
//
//    public String getEstimatedDeliveryByText() {
//        waitForVisibility(estimatedDeliveryBy);
//        return getAttribute(estimatedDeliveryBy);
//    }
//
//    public void clickOnAddToBag() {
//        waitForVisibility(addToBag);
//        safeClick(addToBag);
//    }
//
//    public void clickOnGoToBag() {
//        waitForVisibility(goToBag);
//        safeClick(goToBag);
//    }
//
//    public void clickOnWishlist() {
//        waitForVisibility(wishlist);
//        safeClick(wishlist);
//    }
//
//}
