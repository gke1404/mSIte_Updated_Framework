package pages;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

public class ProductListingPage extends BasePage {

    @AndroidFindBy(accessibility = "Sort By")
    private WebElement sortByButton;
    @AndroidFindBy(accessibility = "Price Low to High")
    private WebElement priceLowToHighButton;
    @AndroidFindBy(accessibility = "Price High to Low")
    private WebElement priceHighToLowButton;
    @AndroidFindBy(accessibility = "Filter")
    private WebElement filterButton;
    @AndroidFindBy(xpath = "//android.view.View[contains(@content-desc,'Sub-Categories')]")
    private WebElement subCategoriesButton;
    @AndroidFindBy(xpath = "//android.view.View[contains(@content-desc,'T-Shirts')]")
    private WebElement tShirtsButton;
    @AndroidFindBy(xpath = "//android.view.View[contains(@content-desc,'Apply')]")
    private WebElement applyFiltersButton;
    @AndroidFindBy(xpath = "//android.view.View[contains(@content-desc,'Brands')]")
    private WebElement brandsButton;
    @AndroidFindBy(xpath = "//android.view.View[contains(@content-desc,'Intune')]")
    private WebElement intuneButton;
    @AndroidFindBy(xpath = "//android.view.View[contains(@content-desc,'Size')]")
    private WebElement sizeButton;
    @AndroidFindBy(xpath = "(//android.view.View[contains(@content-desc,'XL')])[1]")
    private WebElement xlButton;
    @AndroidFindBy(xpath = "(//android.view.View//android.widget.ImageView[3])[2]")
    private WebElement wishlistImageButton;
    @AndroidFindBy(accessibility = "Product is added to the wishlist.")
    private WebElement productAddedToWishlist;
    @AndroidFindBy(accessibility = "Product is removed from the wishlist.")
    private WebElement productRemovedFromWishlist;
    @AndroidFindBy(xpath = "(//android.view.View//android.view.View[2])[1]")
    private WebElement product;
    @AndroidFindBy(xpath = "(//android.view.View//android.widget.ImageView[2])[2]")
    private WebElement similarProductIcon;
    @AndroidFindBy(xpath = "//android.widget.ImageView[@content-desc='Similar Products ']")
    private WebElement similarProduct;
    @AndroidFindBy(accessibility = "Back To Top")
    private WebElement backToTop;




    public ProductListingPage(AppiumDriver driver) {
        super(driver);
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
    }

    public void  clickSortByButton() {
        waitForVisibility(sortByButton);
        click(sortByButton);
    }

    public void  clickPriceLowToHighButton() {
        waitForVisibility(priceLowToHighButton);
        click(priceLowToHighButton);
    }

    public void  clickPriceHighToLowButton() {
        waitForVisibility(priceHighToLowButton);
        click(priceHighToLowButton);
    }

    public void  clickFilterButton() {
        waitForVisibility(filterButton);
        click(filterButton);
    }

    public void  clickSubCategoriesButton() {
        waitForVisibility(subCategoriesButton);
        click(subCategoriesButton);
    }

    public void  clickTShirtsButton() {
        clickSubCategoriesButton();
        waitForVisibility(tShirtsButton);
        click(tShirtsButton);
    }

    public void  clickApplyFiltersButton() {
        waitForVisibility(applyFiltersButton);
        click(applyFiltersButton);
    }

    public String getFilterAppliedText() {
        waitForVisibility(tShirtsButton);
        return tShirtsButton.getAttribute("content-desc");
    }

    public void  clickBrandsButton() {
        waitForVisibility(brandsButton);
        click(brandsButton);
    }

    public void  clickIntuneButton() {
        clickBrandsButton();
        waitForVisibility(intuneButton);
        click(intuneButton);
    }

    public void  clickSizeButton() {
        waitForVisibility(sizeButton);
        click(sizeButton);
    }

    public void  clickXLButton() {
        clickSizeButton();
        waitForVisibility(xlButton);
        click(xlButton);
    }

    public void  clickWishlistImageButton() {
        waitForVisibility(wishlistImageButton);
        click(wishlistImageButton);
    }

    public String getProductAddedToWishlistText() {
        waitForVisibility(productAddedToWishlist);
        return productAddedToWishlist.getAttribute("content-desc");
    }

    public String getProductRemovedFromWishlistText() {
        waitForVisibility(productRemovedFromWishlist);
        return productRemovedFromWishlist.getAttribute("content-desc");
    }

    public void clickTheProduct() {
        waitForVisibility(product);
        waitForClickable(product);
        safeClick(product);
    }

    public void clickTheSimilarProductIcon() {
        waitForVisibility(similarProductIcon);
        click(similarProductIcon);
    }

    public String getSimilarProductText() {
        waitForVisibility(similarProduct);
        return similarProduct.getAttribute("content-desc");
    }

    public void clickTheBackToTop() {
        waitForVisibility(backToTop);
        click(backToTop);
    }
}
