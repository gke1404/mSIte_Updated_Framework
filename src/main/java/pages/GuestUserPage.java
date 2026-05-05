//package pages;
//
//import io.appium.java_client.AppiumDriver;
//import io.appium.java_client.pagefactory.AndroidFindBy;
//import io.appium.java_client.pagefactory.AppiumFieldDecorator;
//import org.openqa.selenium.WebElement;
//import org.openqa.selenium.remote.RemoteWebDriver;
//import org.openqa.selenium.support.PageFactory;
//
//public class GuestUserPage extends BasePage {
//
//    @AndroidFindBy(accessibility = "Login or Signup")
//    private WebElement loginButton;
//
//    public GuestUserPage(AppiumDriver driver) {
//        super(driver);
//        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
//    }
//
//    public String getLoginPopUpText() {
//        waitForVisibility(loginButton);
//        return getAttribute(loginButton);
//    }
//}
