package pages;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

public class ProductDetailsPage extends BasePage {

    @AndroidFindBy(accessibility = "DELIVERY DETAILS")
    private WebElement deliveryDetails;
    @AndroidFindBy(accessibility = "VIEW ALL")
    private WebElement viewAll;
    @AndroidFindBy(accessibility = "Offers")
    private WebElement offers;
    @AndroidFindBy(accessibility = "PRODUCT HIGHLIGHTS")
    private WebElement highlights;
    @AndroidFindBy(accessibility = "Similar Products")
    private WebElement similarProducts;
    @AndroidFindBy(accessibility = "Recommended for You!")
    private WebElement recommendedForYou;
    @AndroidFindBy(xpath = "(//android.view.View//android.view.View//android.view.View[2])[3]")
    private WebElement mSize;
    @AndroidFindBy(xpath = "(//android.widget.EditText)[1]")
    private WebElement pinCodeBox;
    @AndroidFindBy(accessibility = "Check")
    private WebElement check;
    @AndroidFindBy(accessibility = "ADDITIONAL DETAILS")
    private WebElement additionalDetails;
    @AndroidFindBy(accessibility = "Please select the size variant")
    private WebElement sizeVariantSelectMessage;
    @AndroidFindBy(accessibility = "Please enter a valid pincode")
    private WebElement pinCodeInput;
    @AndroidFindBy(xpath = "//android.widget.ImageView[contains(@content-desc,'Estimated Delivery by')]")
    private WebElement estimatedDeliveryBy;
    @AndroidFindBy(accessibility = "Add To Bag")
    private WebElement addToBag;
    @AndroidFindBy(accessibility = "Go To Bag")
    private WebElement goToBag;
    @AndroidFindBy(xpath = "(//android.view.View//android.widget.ImageView)[12]")
    private WebElement wishlist;


    public ProductDetailsPage(AppiumDriver driver) {
        super(driver);
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
    }

    public String getProductName() {
        try {
            waitForVisibility(deliveryDetails);
        } catch (Exception e) {
            scroll("DOWN");
            waitForVisibility(deliveryDetails);
        }
        return deliveryDetails.getAttribute("content-desc");
    }

    public void clickViewAll() {
        waitForVisibility(viewAll);
        click(viewAll);
    }

    public String getOffersText() {
        waitForVisibility(offers);
        return offers.getAttribute("content-desc");
    }

    public String getProductHighlightsText() {
        try {
            waitForVisibility(highlights);
        } catch (Exception e) {
            scroll("DOWN");
            waitForVisibility(highlights);
        }
        return highlights.getAttribute("content-desc");
    }

    public String getSimilarProductsText() {
        for (int i = 0; i < 5; i++) {
            try {
                waitForVisibility(similarProducts);
                return similarProducts.getAttribute("content-desc");
            } catch (Exception e) {
                scroll("DOWN");
            }
        }
        throw new NoSuchElementException("Similar Products element not found after scrolling");
    }

    public String getRecommendedProductsText() {
        for (int i = 0; i < 5; i++) {
            try {
                waitForVisibility(recommendedForYou);
                return recommendedForYou.getAttribute("content-desc");
            } catch (Exception e) {
                scroll("DOWN");
            }
        }
        throw new NoSuchElementException("Recommend for you Products element not found after scrolling");
    }

    public void selectMSize() {
        try {
            waitForVisibility(mSize);
            click(mSize);
        } catch (Exception e) {
            scroll("DOWN");
            waitForVisibility(mSize);
            safeClick(mSize);
        }
    }

    public void enterPinCode(String pinCode) {
        int maxScrolls = 3;
        boolean elementFound = false;

        for (int i = 0; i <= maxScrolls; i++) {
            try {
                if (additionalDetails.isDisplayed()) {
                    safeClick(pinCodeBox);
                    sendKeys(pinCodeBox, pinCode);
                    elementFound = true;
                    break;
                }
            } catch (Exception e) {}

            if (!elementFound && i < maxScrolls) {
                scroll("DOWN");
            }
        }
        if (!elementFound) {
            throw new RuntimeException("Pin code box not found after " + maxScrolls + " scrolls");
        }
    }

    public void clickOnCheck() {
        waitForVisibility(check);
        safeClick(check);
    }

    public String getSelectSizeErrorMessage() {
       waitForVisibility(sizeVariantSelectMessage);
       return sizeVariantSelectMessage.getAttribute("content-desc");
    }

    public String getSelectInvalidErrorMessage() {
        waitForVisibility(pinCodeInput);
        return pinCodeInput.getAttribute("content-desc");
    }

    public String getEstimatedDeliveryByText() {
        waitForVisibility(estimatedDeliveryBy);
        return estimatedDeliveryBy.getAttribute("content-desc");
    }

    public void clickOnAddToBag() {
        waitForVisibility(addToBag);
        safeClick(addToBag);
    }

    public void clickOnGoToBag() {
        waitForVisibility(goToBag);
        safeClick(goToBag);
    }

    public void clickOnWishlist() {
        waitForVisibility(wishlist);
        safeClick(wishlist);
    }

}


