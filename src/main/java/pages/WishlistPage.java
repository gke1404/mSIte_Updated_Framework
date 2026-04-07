package pages;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import io.cucumber.java.en_scouse.An;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

public class WishlistPage extends BasePage {

    @AndroidFindBy(accessibility = "Wishlist")
    private WebElement wishlist;
    @AndroidFindBy(xpath = "//android.view.View[contains(@content-desc,'Products Wishlisted')]")
    private WebElement productsWishlist;
    @AndroidFindBy(xpath = "(//android.view.View[@content-desc='Move To Bag'])[2]")
    private WebElement moveToBag;
    @AndroidFindBy(xpath = "//android.view.View[contains(@content-desc,'M')]")
    private WebElement size;
    @AndroidFindBy(accessibility = "Move To Bag")
    private WebElement moveToBag2;
    @AndroidFindBy(accessibility = "Product Added to bag")
    private WebElement addToBagText;
    @AndroidFindBy(xpath = "(//android.view.View//android.widget.ImageView[3])[1]")
    private WebElement wishlistIcon;
    @AndroidFindBy(xpath = "(//android.widget.ScrollView//android.view.View//android.widget.ImageView[1])[1]")
    private WebElement removeIcon;
    @AndroidFindBy(accessibility = "Remove Item")
    private WebElement removeItem;
    @AndroidFindBy(accessibility = "Removed from your Wishlist")
    private WebElement removeFromWishlist;

    public WishlistPage(AppiumDriver driver) {
        super(driver);
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
    }

    public void clickWishlist() {
        waitForVisibility(wishlist);
        click(wishlist);
    }

    public String getWishlistText() {
        waitForVisibility(productsWishlist);
        return productsWishlist.getAttribute("content-desc");
    }

    public void clickMoveToBag() {
        waitForVisibility(moveToBag);
        click(moveToBag);
    }

    public void clickSize() {
        waitForVisibility(size);
        click(size);
    }

    public  void clickMoveToBag2() {
        waitForVisibility(moveToBag2);
        click(moveToBag2);
    }

    public String getAddToBagText() {
        waitForVisibility(addToBagText);
        return addToBagText.getAttribute("content-desc");
    }

    public void clickWishlistIcon() {
        waitForVisibility(wishlistIcon);
        click(wishlistIcon);
    }

    public void clickRemoveIcon() {
        waitForVisibility(removeIcon);
        click(removeIcon);
    }

    public void clickRemoveItem() {
        waitForVisibility(removeItem);
        click(removeItem);
    }

    public String getRemoveItemText() {
        waitForVisibility(removeFromWishlist);
        return removeFromWishlist.getAttribute("content-desc");
    }
}
