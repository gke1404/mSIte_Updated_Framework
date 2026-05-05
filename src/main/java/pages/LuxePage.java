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
//public class LuxePage extends BasePage{
//
//    @AndroidFindBy(accessibility = "Luxe, Tab 3 of 5")
//    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeImage[@name='Luxe'])[2]")
//    private WebElement luxeTab;
//
//    @AndroidFindBy(accessibility = "All")
//    @iOSXCUITFindBy(accessibility = "All")
//    private WebElement all;
//
//    @AndroidFindBy(xpath = "//android.view.View[contains(@content-desc,'Luxe Brands')]")
//    @iOSXCUITFindBy(xpath = "//XCUIElementTypeOther[contains(@name,'Luxe Brands')]")
//    private WebElement luxeBrandsPage;
//
//    @AndroidFindBy(accessibility = "Men")
//    @iOSXCUITFindBy(accessibility = "Men")
//    private WebElement men;
//    @AndroidFindBy(accessibility = "Women")
//    @iOSXCUITFindBy(accessibility = "Women")
//    private WebElement women;
//
//    @AndroidFindBy(accessibility = "Sunglasses")
//    @iOSXCUITFindBy(accessibility = "Sunglasses")
//    private WebElement sunglasses;
//
//    @AndroidFindBy(accessibility = "BEST SELLERS\nMost Loved, Most Wanted")
//    @iOSXCUITFindBy(accessibility = "BEST SELLERS\nMost Loved, Most Wanted")
//    private WebElement bestSellers;
//
//    @AndroidFindBy(xpath = "//android.widget.FrameLayout[@resource-id=\"android:id/content\"]/android.widget.FrameLayout/android.widget.FrameLayout/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View[2]/android.view.View/android.view.View[5]/android.view.View/android.view.View/android.widget.ImageView[2]")
//    @iOSXCUITFindBy(xpath = "//XCUIElementTypeWindow/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther[2]/XCUIElementTypeOther[2]/XCUIElementTypeOther[2]/XCUIElementTypeOther[2]/XCUIElementTypeOther[2]/XCUIElementTypeOther[3]/XCUIElementTypeOther[2]/XCUIElementTypeOther[3]/XCUIElementTypeOther[2]/XCUIElementTypeOther[6]/XCUIElementTypeOther[2]/XCUIElementTypeOther[2]/XCUIElementTypeImage[2]")
//    private WebElement fragranceBanner;
//
//    @AndroidFindBy(xpath = "//android.view.View[contains(@content-desc,'Fragrances')]")
//    @iOSXCUITFindBy(xpath = "//XCUIElementTypeOther[contains(@name,'Fragrances')]")
//    private WebElement fragranceBannerText;
//
//    @AndroidFindBy(xpath = "//android.widget.FrameLayout[@resource-id=\"android:id/content\"]/android.widget.FrameLayout/android.widget.FrameLayout/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View[2]/android.view.View/android.view.View[5]/android.view.View/android.view.View/android.widget.ImageView[3]")
//    @iOSXCUITFindBy(xpath = "//XCUIElementTypeWindow/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther[2]/XCUIElementTypeOther[2]/XCUIElementTypeOther[2]/XCUIElementTypeOther[2]/XCUIElementTypeOther[2]/XCUIElementTypeOther[3]/XCUIElementTypeOther[2]/XCUIElementTypeOther[3]/XCUIElementTypeOther[2]/XCUIElementTypeOther[6]/XCUIElementTypeOther[2]/XCUIElementTypeOther[2]/XCUIElementTypeImage[3]")
//    private WebElement watchesBanner;
//
//    @AndroidFindBy(xpath = "//android.view.View[contains(@content-desc,'Watches')]")
//    @iOSXCUITFindBy(xpath = "//XCUIElementTypeOther[contains(@name,'Watches')]")
//    private WebElement watchesBannerText;
//
//    @AndroidFindBy(accessibility = "GANT")
//    @iOSXCUITFindBy(accessibility = "GANT")
//    private WebElement gant;
//
//    @AndroidFindBy(xpath = "(//android.view.View[contains(@content-desc,'GANT')])[1]")
//    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeOther[contains(@name,'GANT')])[1]")
//    private WebElement gantPage;
//
//    @AndroidFindBy(accessibility = "Forever New")
//    @iOSXCUITFindBy(accessibility = "Forever New")
//    private WebElement foreverNew;
//
//    @AndroidFindBy(xpath = "(//android.view.View[contains(@content-desc,'Forever New')])[1]")
//    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeOther[contains(@name,'Forever New')])[1]")
//    private WebElement foreverNewPage;
//
//    @AndroidFindBy(accessibility = "Explore All")
//    @iOSXCUITFindBy(accessibility = "Explore All")
//    private WebElement exploreAll;
//
//
//    public LuxePage(AppiumDriver driver) {
//        super(driver);
//        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
//    }
//
//    public String getLuxeBrandsPage() {
//        waitForVisibility(all);
//        return getAttribute(all);
//    }
//
//
//    public void clickLuxeButton() {
//        waitForVisibility(luxeTab);
//        click(luxeTab);
//    }
//
//    public void clickAllCouponsOption() {
//        waitForVisibility(all);
//        click(all);
//    }
//
//    public String getLuxeBrandsPageText() {
//        waitForVisibility(luxeBrandsPage);
//        return getAttribute(luxeBrandsPage);
//    }
//
//    public void clickMen() {
//        waitForVisibility(men);
//        click(men);
//    }
//
//    public void clickWomen() {
//        waitForVisibility(women);
//        click(women);
//    }
//
//    public void clickSunglasses() {
//        waitForVisibility(sunglasses);
//        click(sunglasses);
//    }
//
//    public void scrollToBestSellers() {
//        waitForVisibility(bestSellers);
//        scrollToElement(bestSellers);
//    }
//
//    public void clickFragranceBanner() {
//        scrollToBestSellers();
//        waitForVisibility(fragranceBanner);
//        click(fragranceBanner);
//    }
//
//    public String getFragranceBannerText() {
//        waitForVisibility(fragranceBannerText);
//        return getAttribute(fragranceBannerText);
//    }
//
//    public void clickWatchesBanner() {
//        scrollToBestSellers();
//        waitForVisibility(watchesBanner);
//        click(watchesBanner);
//    }
//
//    public String getWatchesBannerText() {
//        waitForVisibility(watchesBannerText);
//        return getAttribute(watchesBannerText);
//    }
//
//    public void clickGant() {
//        scrollToElement(gant);
//        waitForVisibility(gant);
//        click(gant);
//    }
//
//    public String getGantPage() {
//        waitForVisibility(gantPage);
//        return getAttribute(gantPage);
//    }
//
//    public void clickForeverNew() {
//        scrollToElement(foreverNew);
//        waitForVisibility(foreverNew);
//        click(foreverNew);
//    }
//
//    public String getForeverNewPage() {
//        waitForVisibility(foreverNewPage);
//        return getAttribute(foreverNewPage);
//    }
//
//    public void clickExploreAll() {
//        scrollToElement(exploreAll);
//        waitForVisibility(exploreAll);
//        click(exploreAll);
//    }
//}
