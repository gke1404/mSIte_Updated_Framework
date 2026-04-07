package pages;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import io.cucumber.java.en_scouse.An;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

public class CheckoutPage extends BasePage{

    @AndroidFindBy(accessibility = "Place Order")
    private WebElement placeOrder;
    @AndroidFindBy(accessibility = "DELIVERY & PICKUP OPTIONS")
    private WebElement deliveryOption;
    @AndroidFindBy(accessibility = "Change")
    private WebElement change;
    @AndroidFindBy(accessibility = "Add New Address")
    private WebElement addNewAddress;


    public CheckoutPage(AppiumDriver driver) {
        super(driver);
        PageFactory.initElements(new AppiumFieldDecorator(driver),this);
    }


    public void clickPlaceOrder() {
        waitForVisibility(placeOrder);
        click(placeOrder);
    }

    public String getDeliveryOption() {
        waitForVisibility(deliveryOption);
        return deliveryOption.getAttribute("content-desc");
    }

    public void clickChange() {
        waitForVisibility(change);
        safeClick(change);
    }

    public void clickAddNewAddress() {
        waitForVisibility(addNewAddress);
        safeClick(addNewAddress);
    }
}
