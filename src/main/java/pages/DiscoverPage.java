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
//public class DiscoverPage extends BasePage {
//
//    @AndroidFindBy(accessibility = "Discover, Tab 2 of 5")
//    @iOSXCUITFindBy(accessibility = "Discover")
//    private WebElement discoverTab;
//
//    @AndroidFindBy(accessibility = "Discover")
//    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Discover']")
//    private WebElement discover;
//
//    @AndroidFindBy(accessibility = "Men")
//    @iOSXCUITFindBy(accessibility = "Men")
//    private WebElement men;
//
//    @AndroidFindBy(accessibility = "Casual Wear")
//    @iOSXCUITFindBy(accessibility = "Casual Wear")
//    private WebElement casualWear;
//
//    @AndroidFindBy(accessibility = "Show All")
//    @iOSXCUITFindBy(accessibility = "Show All")
//    private WebElement showAll;
//
//    @AndroidFindBy(xpath = "(//android.view.View[contains(@content-desc,'Casual Wear')])[1]")
//    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeOther[contains(@name,'Casual Wear')])[1]")
//    private WebElement casualWearPage;
//
//    @AndroidFindBy(accessibility = "Indian & Festive Wear")
//    @iOSXCUITFindBy(accessibility = "Indian & Festive Wear")
//    private WebElement indianWear;
//
//    @AndroidFindBy(xpath = "//android.view.View[contains(@content-desc,'Indian & Festive Wear')]")
//    @iOSXCUITFindBy(xpath = "//XCUIElementTypeOther[contains(@name,'Indian & Festive Wear')]")
//    private WebElement indianWearPage;
//
//    @AndroidFindBy(accessibility = "Women")
//    @iOSXCUITFindBy(accessibility = "Women")
//    private WebElement women;
//
//    @AndroidFindBy(accessibility = "Westernwear")
//    @iOSXCUITFindBy(accessibility = "Westernwear")
//    private WebElement westernWear;
//
//    @AndroidFindBy(xpath = "//android.view.View[contains(@content-desc,'Westernwear')]")
//    @iOSXCUITFindBy(xpath = "//XCUIElementTypeOther[contains(@name,'Westernwear')]")
//    private WebElement westernWearPage;
//
//    @AndroidFindBy(accessibility = "Athleisure")
//    @iOSXCUITFindBy(accessibility = "Athleisure")
//    private WebElement athleisure;
//
//    @AndroidFindBy(xpath = "(//android.view.View[contains(@content-desc,'Athleisure')])[1]")
//    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeOther[contains(@name,'Athleisure')])[1]")
//    private WebElement athleisurePage;
//
//    @AndroidFindBy(accessibility = "Kids")
//    @iOSXCUITFindBy(accessibility = "Kids")
//    private WebElement kids;
//
//    @AndroidFindBy(accessibility = "Girls")
//    @iOSXCUITFindBy(accessibility = "Girls")
//    private WebElement girl;
//
//    @AndroidFindBy(xpath = "(//android.view.View[contains(@content-desc,'Girls')])[1]")
//    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeOther[contains(@name,'Girls')])[1]")
//    private WebElement girlPage;
//
//    @AndroidFindBy(accessibility = "Boys")
//    @iOSXCUITFindBy(accessibility = "Boys")
//    private WebElement boys;
//
//    @AndroidFindBy(xpath = "(//android.view.View[contains(@content-desc,'Boys')])[1]")
//    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeOther[contains(@name,'Boys')])[1]")
//    private WebElement boysPage;
//
//    @AndroidFindBy(accessibility = "Beauty")
//    @iOSXCUITFindBy(accessibility = "Beauty")
//    private WebElement beauty;
//
//    @AndroidFindBy(accessibility = "Makeup")
//    @iOSXCUITFindBy(accessibility = "Makeup")
//    private WebElement makeup;
//
//    @AndroidFindBy(xpath = "//android.view.View[contains(@content-desc,'Makeup')]")
//    @iOSXCUITFindBy(xpath = "//XCUIElementTypeOther[contains(@name,'Makeup')]")
//    private WebElement makeupPage;
//
//    @AndroidFindBy(accessibility = "Skin")
//    @iOSXCUITFindBy(accessibility = "Skin")
//    private WebElement skin;
//
//    @AndroidFindBy(xpath = "//android.view.View[contains(@content-desc,'Skin')]")
//    @iOSXCUITFindBy(xpath = "//XCUIElementTypeOther[contains(@name,'Skin')]")
//    private WebElement skinPage;
//
//    @AndroidFindBy(accessibility = "Watches")
//    @iOSXCUITFindBy(accessibility = "Watches")
//    private WebElement watches;
//
//    @AndroidFindBy(accessibility = "Mens Watches")
//    @iOSXCUITFindBy(accessibility = "Mens Watches")
//    private WebElement menWatches;
//
//    @AndroidFindBy(xpath = "(//android.view.View[contains(@content-desc,'Watches')])[1]")
//    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeOther[contains(@name,'Watches')])[1]")
//    private WebElement watchesPage;
//
//    @AndroidFindBy(accessibility = "Womens Watches")
//    @iOSXCUITFindBy(accessibility = "Womens Watches")
//    private WebElement womenWatches;
//
//    @AndroidFindBy(accessibility = "Kids Watches")
//    @iOSXCUITFindBy(accessibility = "Kids Watches")
//    private WebElement kidsWatches;
//
//    @AndroidFindBy(accessibility = "Gifts")
//    @iOSXCUITFindBy(accessibility = "Gifts")
//    private WebElement gifts;
//
//    @AndroidFindBy(accessibility = "Gifts For Her")
//    @iOSXCUITFindBy(accessibility = "Gifts For Her")
//    private WebElement giftsForHer;
//
//    @AndroidFindBy(xpath = "//android.view.View[contains(@content-desc,'gifts')]")
//    @iOSXCUITFindBy(xpath = "//XCUIElementTypeOther[contains(@name,'gifts')]")
//    private WebElement giftsForHerPage;
//
//    @AndroidFindBy(accessibility = "Gifts For Him")
//    @iOSXCUITFindBy(accessibility = "Gifts For Him")
//    private WebElement giftsForHim;
//
//    @AndroidFindBy(accessibility = "Home")
//    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeImage[@name='Home'])[1]")
//    private WebElement home;
//
//    @AndroidFindBy(accessibility = "Bedding")
//    @iOSXCUITFindBy(accessibility = "Bedding")
//    private WebElement bedding;
//
//    @AndroidFindBy(xpath = "//android.view.View[contains(@content-desc,'Bedding')]")
//    @iOSXCUITFindBy(xpath = "//XCUIElementTypeOther[contains(@name,'Bedding')]")
//    private WebElement beddingPage;
//
//    @AndroidFindBy(accessibility = "Living")
//    @iOSXCUITFindBy(accessibility = "Living")
//    private WebElement living;
//
//    @AndroidFindBy(xpath = "//android.view.View[contains(@content-desc,'Living')]")
//    @iOSXCUITFindBy(xpath = "//XCUIElementTypeOther[contains(@name,'Living')]")
//    private WebElement livingPage;
//
//    @AndroidFindBy(accessibility = "Formal Wear")
//    @iOSXCUITFindBy(accessibility = "Formal Wear")
//    private WebElement formalWear;
//
//    @AndroidFindBy(xpath = "(//android.view.View[contains(@content-desc,'Formal Wear')])[1]")
//    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeOther[contains(@name,'Formal Wear')])[1]")
//    private WebElement formalWearPage;
//
//    @AndroidFindBy(accessibility = "Winterwear")
//    @iOSXCUITFindBy(accessibility = "Winterwear")
//    private WebElement winterwear;
//
//    @AndroidFindBy(xpath = "//android.view.View[contains(@content-desc,'Winterwear')]")
//    @iOSXCUITFindBy(xpath = "//XCUIElementTypeOther[contains(@name,'Winterwear')]")
//    private WebElement winterwearPage;
//
//    @AndroidFindBy(accessibility = "Kids Accessories")
//    @iOSXCUITFindBy(accessibility = "Kids Accessories")
//    private WebElement kidsAccessories;
//
//    @AndroidFindBy(xpath = "//android.view.View[contains(@content-desc,'Kids Accessories')]")
//    @iOSXCUITFindBy(xpath = "//XCUIElementTypeOther[contains(@name,'Kids Accessories')]")
//    private WebElement kidsAccessoriesPage;
//
//    @AndroidFindBy(accessibility = "Hair")
//    @iOSXCUITFindBy(accessibility = "Hair")
//    private WebElement hair;
//
//    @AndroidFindBy(xpath = "(//android.view.View[contains(@content-desc,'Hair')])[1]")
//    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeOther[contains(@name,'Hair')])[1]")
//    private WebElement hairPage;
//
//    @AndroidFindBy(accessibility = "House Warming Gift")
//    @iOSXCUITFindBy(accessibility = "House Warming Gift")
//    private WebElement houseWarmingGift;
//
//
//    public DiscoverPage(AppiumDriver driver) {
//        super(driver);
//        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
//    }
//
//    public  void clickDiscoverTab() {
//        waitForVisibility(discoverTab);
//        click(discoverTab);
//    }
//
//    public String getDiscoverTabText() {
//        waitForVisibility(discover);
//        return getAttribute(discover);
//    }
//
//    public  void clickMen() {
//        waitForVisibility(men);
//        click(men);
//    }
//
//    public void  clickCasualWear() {
//        waitForVisibility(casualWear);
//        click(casualWear);
//    }
//
//    public void  clickShowAll() {
//        waitForVisibility(showAll);
//        click(showAll);
//    }
//
//    public String getCausalWearText() {
//        waitForVisibility(casualWearPage);
//        return getAttribute(casualWearPage);
//    }
//
//    public void  clickIndianWear() {
//        waitForVisibility(indianWear);
//        click(indianWear);
//    }
//
//    public String getIndianWearText() {
//        waitForVisibility(indianWearPage);
//        return getAttribute(indianWearPage);
//    }
//
//    public void  clickWomen() {
//        waitForVisibility(women);
//        click(women);
//    }
//
//    public void  clickWesternWear() {
//        waitForVisibility(westernWear);
//        click(westernWear);
//    }
//
//    public String getWesternWearText() {
//        waitForVisibility(westernWearPage);
//        return getAttribute(westernWearPage);
//    }
//
//    public void  clickAthleisure() {
//        waitForVisibility(athleisure);
//        click(athleisure);
//    }
//
//    public String getAthleisureText() {
//        waitForVisibility(athleisurePage);
//        return getAttribute(athleisurePage);
//    }
//
//    public void  clickKids() {
//        waitForVisibility(kids);
//        click(kids);
//    }
//
//    public void clickGirl() {
//        waitForVisibility(girl);
//        click(girl);
//    }
//
//    public String getGirlText() {
//        waitForVisibility(girlPage);
//        return getAttribute(girlPage);
//    }
//
//    public void  clickBoys() {
//        waitForVisibility(boys);
//        click(boys);
//    }
//
//    public String getBoysText() {
//        waitForVisibility(boysPage);
//        return getAttribute(boysPage);
//    }
//
//    public void  clickBeauty() {
//        waitForVisibility(beauty);
//        click(beauty);
//    }
//
//    public void  clickMakeup() {
//        waitForVisibility(makeup);
//        click(makeup);
//    }
//
//    public String getMakeupText() {
//        waitForVisibility(makeupPage);
//        return getAttribute(makeupPage);
//    }
//
//    public void  clickSkin() {
//        waitForVisibility(skin);
//        click(skin);
//    }
//
//    public String getSkinText() {
//        waitForVisibility(skinPage);
//        return getAttribute(skinPage);
//    }
//
//    public void  clickWatches() {
//        waitForVisibility(watches);
//        click(watches);
//    }
//
//    public void clickMenWatches() {
//        waitForVisibility(menWatches);
//        click(menWatches);
//    }
//
//    public String getMenWatchesText() {
//        waitForVisibility(watchesPage);
//        return getAttribute(watchesPage);
//    }
//
//    public void  clickWomenWatches() {
//        waitForVisibility(womenWatches);
//        click(womenWatches);
//    }
//
//    public void clickKidsWatches() {
//        waitForVisibility(kidsWatches);
//        click(kidsWatches);
//    }
//
//    public void clickGifts() {
//        waitForVisibility(gifts);
//        click(gifts);
//    }
//
//    public void clickGiftsForHer() {
//        waitForVisibility(giftsForHer);
//        click(giftsForHer);
//    }
//
//    public String getGiftsForHerText() {
//        waitForVisibility(giftsForHerPage);
//        return getAttribute(giftsForHerPage);
//    }
//
//    public void  clickGiftsForHim() {
//        waitForVisibility(giftsForHim);
//        click(giftsForHim);
//    }
//
//    public void clickHome() {
//        waitForVisibility(home);
//        click(home);
//    }
//
//    public void clickBedding() {
//        waitForVisibility(bedding);
//        click(bedding);
//    }
//
//    public String getBeddingText() {
//        waitForVisibility(beddingPage);
//        return getAttribute(beddingPage);
//    }
//
//    public void clickLiving() {
//        waitForVisibility(living);
//        click(living);
//    }
//
//    public String getLivingText() {
//        waitForVisibility(livingPage);
//        return getAttribute(livingPage);
//    }
//
//    public void clickFormalWear() {
//        waitForVisibility(formalWear);
//        click(formalWear);
//    }
//
//    public String getFormalWearText() {
//        waitForVisibility(formalWearPage);
//        return getAttribute(formalWearPage);
//    }
//
//    public void  clickWinterWear() {
//        waitForVisibility(winterwear);
//        click(winterwear);
//    }
//
//    public String getWinterWearText() {
//        waitForVisibility(winterwearPage);
//        return getAttribute(winterwearPage);
//    }
//
//    public void  clickKidsAccessories() {
//        waitForVisibility(kidsAccessories);
//        click(kidsAccessories);
//    }
//
//    public String getKidsAccessoriesText() {
//        waitForVisibility(kidsAccessoriesPage);
//        return getAttribute(kidsAccessoriesPage);
//    }
//
//    public void clickHair() {
//        waitForVisibility(hair);
//        click(hair);
//    }
//
//    public String getHairText() {
//        waitForVisibility(hairPage);
//        return getAttribute(hairPage);
//    }
//
//    public void clickHouseWarmGifts() {
//        waitForVisibility(houseWarmingGift);
//        click(houseWarmingGift);
//    }
//}
