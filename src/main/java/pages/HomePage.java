package pages;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

public class HomePage extends BasePage {

    @AndroidFindBy(accessibility = "Home, Tab 1 of 5")
    private WebElement homeTab;
    @AndroidFindBy(accessibility = "Men")
    private WebElement men;
    @AndroidFindBy(accessibility = "Casual Wear")
    private WebElement casualWear;
    @AndroidFindBy(accessibility = "(//android.view.View[contains(@content-desc,'Casual Wear')])[1]")
    private WebElement casualWearPage;

    public HomePage(AppiumDriver driver) {
        super(driver);
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
    }

    public void clickOnHomeButton() {
        waitForVisibility(homeTab);
        click(homeTab);
    }

    public void clickOnMenCategory() {
        waitForVisibility(men);
        click(men);
    }

    public void clickOnCasualWear() {
        waitForVisibility(casualWear);
        click(casualWear);
    }

    public String getCasualWearPageTitle() {
        waitForVisibility(casualWearPage);
        return casualWearPage.getAttribute("content-desc");
    }

}
