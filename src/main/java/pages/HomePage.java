package pages;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.ios.IOSDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

public class HomePage extends BasePage {

    @AndroidFindBy(accessibility = "Get Started")
    private WebElement getStarted;

    @AndroidFindBy(accessibility = "Home, Tab 1 of 5")
    @iOSXCUITFindBy(accessibility = "Home")
    private WebElement homeTab;

    @AndroidFindBy(accessibility = "Men")
    @iOSXCUITFindBy(accessibility = "Men")
    private WebElement men;

    @AndroidFindBy(accessibility = "Casual Wear")
    @iOSXCUITFindBy(accessibility = "Casual Wear")
    private WebElement casualWear;

    public HomePage(AppiumDriver driver) {
        super(driver);
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
    }

    public void clickGetStarted() {
        if (driver instanceof IOSDriver) {
            return;
        }
        waitForVisibility(getStarted);
        safeClick(getStarted);
    }
    public void clickOnHomeButton() {
        waitForVisibility(homeTab);
        safeClick(homeTab);
    }

    public void clickOnMenCategory() {
        waitForVisibility(men);
        click(men);
    }

    public void clickOnCasualWear() {
        waitForVisibility(casualWear);
        click(casualWear);
    }

}
