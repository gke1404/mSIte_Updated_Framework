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
//public class ProductListingPage extends BasePage {
//
//    @AndroidFindBy(xpath = "//android.widget.ImageView[@content-desc='Sort By']")
//    @iOSXCUITFindBy(xpath = "//XCUIElementTypeImage[@name='Sort By']")
//    private WebElement sortByButton;
//
//    @AndroidFindBy(accessibility = "Price Low to High")
//    @iOSXCUITFindBy(accessibility = "Price Low to High")
//    private WebElement priceLowToHighButton;
//
//    @AndroidFindBy(accessibility = "Price High to Low")
//    @iOSXCUITFindBy(accessibility = "Price High to Low")
//    private WebElement priceHighToLowButton;
//
//    @AndroidFindBy(xpath = "//android.widget.ImageView[@content-desc='Filter']")
//    @iOSXCUITFindBy(xpath = "//XCUIElementTypeImage[@name='Filter']")
//    private WebElement filterButton;
//
//    @AndroidFindBy(xpath = "//android.view.View[contains(@content-desc,'Sub-Categories')]")
//    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'Sub-Categories')]")
//    private WebElement subCategoriesButton;
//
//    @AndroidFindBy(xpath = "//android.view.View[contains(@content-desc,'T-Shirts')]")
//    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='T-Shirts']")
//    private WebElement tShirtsButton;
//
//    @AndroidFindBy(xpath = "//android.view.View[contains(@content-desc,'Apply')]")
//    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'Apply')]")
//    private WebElement applyFiltersButton;
//
//    @AndroidFindBy(xpath = "//android.view.View[contains(@content-desc,'Brands')]")
//    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'Brands')]")
//    private WebElement brandsButton;
//
//    @AndroidFindBy(xpath = "//android.view.View[contains(@content-desc,'Intune')]")
//    @iOSXCUITFindBy(xpath = "//XCUIElementTypeOther[contains(@name,'Intune')]")
//    private WebElement intuneButton;
//
//    @AndroidFindBy(xpath = "//android.view.View[contains(@content-desc,'Size')]")
//    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'Size')]")
//    private WebElement sizeButton;
//
//    @AndroidFindBy(xpath = "(//android.view.View[contains(@content-desc,'XL')])[1]")
//    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeOther[contains(@name,'XL')])[1]")
//    private WebElement xlButton;
//
//    @AndroidFindBy(xpath = "(//android.view.View//android.widget.ImageView[3])[2]")
//    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeOther//XCUIElementTypeImage[3])[2]")
//    private WebElement wishlistImageButton;
//
//    @AndroidFindBy(accessibility = "Product is added to the wishlist.")
//    @iOSXCUITFindBy(accessibility = "Product is added to the wishlist.")
//    private WebElement productAddedToWishlist;
//
//    @AndroidFindBy(accessibility = "Product is removed from the wishlist.")
//    @iOSXCUITFindBy(accessibility = "Product is removed from the wishlist.")
//    private WebElement productRemovedFromWishlist;
//
//    @AndroidFindBy(xpath = "(//android.view.View//android.view.View[2])[1]")
//    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeOther[1]//XCUIElementTypeOther[3]//XCUIElementTypeOther)[1]")
//    private WebElement product;
//
//    @AndroidFindBy(xpath = "(//android.view.View//android.widget.ImageView[2])[2]")
//    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeOther//XCUIElementTypeImage[2])[2]")
//    private WebElement similarProductIcon;
//
//    @AndroidFindBy(accessibility = "Back To Top")
//    @iOSXCUITFindBy(accessibility = "Back To Top")
//    private WebElement backToTop;
//
//
//    public ProductListingPage(AppiumDriver driver) {
//        super(driver);
//        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
//    }
//
//    public void  clickSortByButton() {
//        waitForVisibility(sortByButton);
//        click(sortByButton);
//    }
//
//    public void  clickPriceLowToHighButton() {
//        waitForVisibility(priceLowToHighButton);
//        click(priceLowToHighButton);
//    }
//
//    public void  clickPriceHighToLowButton() {
//        waitForVisibility(priceHighToLowButton);
//        click(priceHighToLowButton);
//    }
//
//    public void  clickFilterButton() {
//        waitForVisibility(filterButton);
//        click(filterButton);
//    }
//
//    public void  clickSubCategoriesButton() {
//        waitForVisibility(subCategoriesButton);
//        click(subCategoriesButton);
//    }
//
//    public void  clickTShirtsButton() {
//        clickSubCategoriesButton();
//        waitForVisibility(tShirtsButton);
//        click(tShirtsButton);
//    }
//
//    public void  clickApplyFiltersButton() {
//        waitForVisibility(applyFiltersButton);
//        click(applyFiltersButton);
//    }
//
//    public String getFilterAppliedText() {
//        waitForVisibility(tShirtsButton);
//        return getAttribute(tShirtsButton);
//    }
//
//    public void  clickBrandsButton() {
//        waitForVisibility(brandsButton);
//        click(brandsButton);
//    }
//
//    public void  clickIntuneButton() {
//        clickBrandsButton();
//        waitForVisibility(intuneButton);
//        click(intuneButton);
//    }
//
//    public void  clickSizeButton() {
//        waitForVisibility(sizeButton);
//        click(sizeButton);
//    }
//
//    public void  clickXLButton() {
//        clickSizeButton();
//        waitForVisibility(xlButton);
//        click(xlButton);
//    }
//
//    public void  clickWishlistImageButton() {
//        waitForVisibility(wishlistImageButton);
//        click(wishlistImageButton);
//    }
//
//    public String getProductAddedToWishlistText() {
//        waitForVisibility(productAddedToWishlist);
//        return getAttribute(productAddedToWishlist);
//    }
//
//    public String getProductRemovedFromWishlistText() {
//        waitForVisibility(productRemovedFromWishlist);
//        return getAttribute(productRemovedFromWishlist);
//    }
//
//    public void clickTheProduct() {
//        waitForVisibility(product);
//        waitForClickable(product);
//        safeClick(product);
//    }
//
//    public void clickTheSimilarProductIcon() {
//        waitForVisibility(similarProductIcon);
//        click(similarProductIcon);
//    }
//
//    public void clickTheBackToTop() {
//        waitForVisibility(backToTop);
//        click(backToTop);
//    }
//}
