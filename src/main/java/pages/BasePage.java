package pages;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.PerformsTouchActions;
import io.appium.java_client.TouchAction;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.nativekey.AndroidKey;
import io.appium.java_client.android.nativekey.KeyEvent;
import io.appium.java_client.ios.IOSDriver;
import io.appium.java_client.touch.offset.ElementOption;
import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.*;
import java.util.NoSuchElementException;

public class BasePage {
    protected AppiumDriver driver;
    protected WebDriverWait wait;


    public BasePage(AppiumDriver driver) {
        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(30));
    }

    public void clickUsingActions(WebElement locator) {
        new Actions(driver).moveToElement(locator).click().perform();
    }

    public void waitForVisibility(WebElement element) {
        wait.until(ExpectedConditions.visibilityOf(element));
    }

    public void closeKeyboardBeforeNextField() {
        try {
            if (driver instanceof IOSDriver) {
                ((IOSDriver) driver).executeScript("mobile: hideKeyboard", Map.of());
            } else if (driver instanceof AndroidDriver) {
                driver.navigate().back();
            }
        } catch (Exception ignored) {
        }
    }

    public void waitForStaleness(WebElement element) {
        wait.until(ExpectedConditions.stalenessOf(element));
    }

    public WebElement waitForVisibility(By element) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(element));
        return null;
    }

    public void waitForClickable(WebElement element) {
        wait.until(ExpectedConditions.elementToBeClickable(element));
    }

    public void safeClick(WebElement element) {
        try {
            element.click();
        } catch (Exception e) {
            if (driver instanceof IOSDriver) {
                String elementId = element.getAttribute("elementId");
                driver.executeScript("mobile: tap", Map.of(
                        "elementId", elementId
                ));
            } else {
                new TouchAction<>((PerformsTouchActions) driver)
                        .tap(ElementOption.element(element))
                        .perform();
            }
        }
    }

    public boolean elementExistOrNot(By element) {
        try {
            if (driver.findElements(element).size() > 0)
                return true;
        } catch (Exception err) {
            return false;
        }
        return false;
    }

    public void clear(By element) {
        WebElement ele = (WebElement) driver.findElement(element);
        waitForVisibility(ele);
        ele.clear();
    }

    public void clear(WebElement element) {
        waitForVisibility(element);
        element.clear();
    }

    public void sendKeys(By element, String txt) {
        waitForVisibility(element);
        WebElement ele = driver.findElement(element);
        clear(element);
        ele.sendKeys(txt);
    }

    public void sendKeys(WebElement element, String txt) {
        waitForVisibility(element);
        clear(element);
        element.sendKeys(txt);
    }

    public void click(By element) {
        waitForVisibility(element);
        driver.findElement(element).click();
    }

    public void click(WebElement element) {
        waitForVisibility(element);
        element.click();
    }

    public String getAttribute(By element, String attribute) {
        WebElement ele = (WebElement) driver.findElement(element);
        waitForVisibility(ele);
        return ele.getAttribute(attribute);
    }

    public String getAttribute(WebElement element) {
        try {
            if (driver instanceof AndroidDriver) {
                return element.getAttribute("content-desc");

            } else if (driver instanceof IOSDriver) {

                String label = element.getAttribute("label");
                if (label != null && !label.isEmpty()) {
                    return label;
                }

                String name = element.getAttribute("name");
                if (name != null && !name.isEmpty()) {
                    return name;
                }

                String value = element.getAttribute("value");
                if (value != null && !value.isEmpty()) {
                    return value;
                }

                throw new RuntimeException("No readable iOS attribute found");

            } else {
                throw new RuntimeException("Unsupported driver type");
            }

        } catch (Exception e) {
            throw new RuntimeException("Failed to fetch element text: " + e);
        }
    }

    public void scrollToElement(WebElement locator) {
        if (driver instanceof IOSDriver) {
            driver.executeScript("mobile: scroll", Map.of(
                    "direction", "down"
            ));
        } else {
            scroll("DOWN");
        }
    }

    public boolean isElementPresent(WebElement locator, int timeout) {
        try {
            wait.until(ExpectedConditions.visibilityOf(locator));
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public String getReadableElementName(WebElement locator) {
        try {

            if (driver instanceof AndroidDriver) {
                String contentDesc = locator.getAttribute("content-desc");
                return contentDesc != null && !contentDesc.isEmpty()
                        ? contentDesc
                        : locator.getText();
            } else {
                String name = locator.getAttribute("name");
                if (name != null && !name.isEmpty()) {
                    return name;
                }
                String label = locator.getAttribute("label");
                return label != null && !label.isEmpty()
                        ? label
                        : locator.getText();
            }

        } catch (Exception e) {
            return locator.toString(); // fallback
        }
    }


    public boolean isElementDisplayed(By element) {
        try {
            waitForVisibility(element);
        } catch (TimeoutException | NoSuchElementException exception) {
            return false;
        }
        return true;
    }

    public boolean isElementDisplayed(WebElement element) {
        try {
            waitForVisibility(element);
            return element.isDisplayed();
        } catch (TimeoutException | NoSuchElementException exception) {
            return false;
        }
//        return true;
    }

    public static <T> T getNestedValue(Map map, String... keys) {
        Object value = map;
        for (String key : keys) {
            value = ((Map) value).get(key);
        }
        return (T) value;
    }

    public String generateDate(String dateFormat, int dateDiff) {
        Date dt = new Date();
        Calendar c = Calendar.getInstance();
        c.setTime(dt);
        c.add(Calendar.DATE, dateDiff);
        dt = c.getTime();
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(dateFormat);
        String date = simpleDateFormat.format(dt);
        return date;
    }

    public String generateTimeInUtc(String timeFormat, int timeDiff) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(timeFormat);
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
        Calendar cal = Calendar.getInstance();
        cal.add(Calendar.MINUTE, timeDiff);
        String date = simpleDateFormat.format(cal.getTime());
        return date;
    }

    public boolean isElementPresentWithText(String elementText) {
        return isElementDisplayed(By.xpath("//*[contains(@text,'" + elementText + "')]"));
    }

    public static String getInputFieldText(WebElement inputField) {
        try {
            if (inputField != null) {
                String text = inputField.getAttribute("text");
                return text != null ? text.trim() : "";
            } else {
                System.out.println("Input field element is null.");
                return "";
            }
        } catch (Exception e) {
            System.out.println("An error occurred while fetching the input field text: " + e.getMessage());
            e.printStackTrace();
            return "";
        }
    }


    public void scroll(String direction) {
        int screenHeight = driver.manage().window().getSize().getHeight();
        int screenWidth = driver.manage().window().getSize().getWidth();

        int startX = screenWidth / 2;
        int startY = 0;
        int endX = 0, endY = 0;

        switch (direction) {
            case "DOWN":
                startY = (int) (screenHeight * 0.8); // Start at 80% of the screen height
                endY = (int) (screenHeight * 0.2);   // End at 20% of the screen height
                break;
            case "UP":
                startY = (int) (screenHeight * 0.2); // Start at 20% of the screen height
                endY = (int) (screenHeight * 0.8);   // End at 80% of the screen height
                break;
            default:
                throw new IllegalArgumentException("Invalid direction: " + direction);
        }

        // Perform the scroll action using the helper method
        performSwipe(startX, startY, startX, endY);
    }

    public void swipe(String direction) {

        int screenHeight = driver.manage().window().getSize().getHeight();
        int screenWidth = driver.manage().window().getSize().getWidth();

        int startX = 0, startY = 0, endX = 0, endY = 0;

        switch (direction) {

            case "UP":
                startX = (int) (screenWidth * 0.15);   //LEFT SIDE
                startY = (int) (screenHeight * 0.8);
                endX = startX;
                endY = (int) (screenHeight * 0.2);
                break;

            case "DOWN":
                startX = (int) (screenWidth * 0.15);   //LEFT SIDE
                startY = (int) (screenHeight * 0.2);
                endX = startX;
                endY = (int) (screenHeight * 0.8);
                break;

            case "LEFT":
                startX = (int) (screenWidth * 0.8);
                startY = screenHeight / 2;
                endX = (int) (screenWidth * 0.2);
                endY = startY;
                break;

            case "RIGHT":
                startX = (int) (screenWidth * 0.2);
                startY = screenHeight / 2;
                endX = (int) (screenWidth * 0.8);
                endY = startY;
                break;

            default:
                throw new IllegalArgumentException("Invalid direction: " + direction);
        }

        performSwipe(startX, startY, endX, endY);
    }

    // Helper Method to Perform Swipe Gesture
    private void performSwipe(int startX, int startY, int endX, int endY) {
        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
        Sequence swipe = new Sequence(finger, 1);

        swipe.addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), startX, startY));
        swipe.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
        swipe.addAction(finger.createPointerMove(Duration.ofMillis(1000), PointerInput.Origin.viewport(), endX, endY));
        swipe.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

        driver.perform(Arrays.asList(swipe));
    }

    public void clickElementWithScroll(WebElement element) {
        int maxScrollAttempts = 5;
        int attempt = 0;

        while (attempt < maxScrollAttempts) {
            try {
                waitForVisibility(element);
                element.click();
                return;
            } catch (Exception e) {
                scroll("DOWN");
                attempt++;
                try {
                    Thread.sleep(200);
                } catch (InterruptedException ex) {
                    Thread.currentThread().interrupt();
                    throw new RuntimeException("Thread interrupted while scrolling", ex);
                }
            }
        }
        throw new RuntimeException("Unable to click element after scrolling " + maxScrollAttempts + " times");
    }

    public void scrollToElementAndFocus(WebElement element) {
        int maxScrollAttempts = 6;

        for (int attempt = 0; attempt < maxScrollAttempts; attempt++) {
            try {
                if (isElementReachableAboveKeyboard(element)) {
                    safeClick(element);
                    return;
                }
            } catch (Exception ignored) {
            }

            scrollUpInVisibleArea();
            pauseAfterScroll();
        }
        throw new RuntimeException("Unable to focus element after scrolling " + maxScrollAttempts + " times");
    }

    private boolean isElementReachableAboveKeyboard(WebElement element) {
        if (!element.isDisplayed()) {
            return false;
        }

        int screenHeight = driver.manage().window().getSize().getHeight();
        int safeBottomY = (int) (screenHeight * 0.60);
        Rectangle rect = element.getRect();
        int elementCenterY = rect.getY() + rect.getHeight() / 2;

        return elementCenterY > 0 && elementCenterY <= safeBottomY;
    }

    private void scrollUpInVisibleArea() {
        Dimension size = driver.manage().window().getSize();
        int centerX = size.width / 2;
        int startY = (int) (size.height * 0.55);
        int endY = (int) (size.height * 0.22);

        if (driver instanceof IOSDriver) {
            Map<String, Object> swipeParams = new HashMap<>();
            swipeParams.put("duration", 0.2);
            swipeParams.put("fromX", centerX);
            swipeParams.put("fromY", startY);
            swipeParams.put("toX", centerX);
            swipeParams.put("toY", endY);
            driver.executeScript("mobile: dragFromToForDuration", swipeParams);
            return;
        }

        performSwipe(centerX, startY, centerX, endY);
    }

    private void pauseAfterScroll() {
        try {
            Thread.sleep(300);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new RuntimeException("Thread interrupted while waiting after scroll", e);
        }
    }

    public void tapElement(WebElement element) {

        if (!element.isDisplayed()) {
            throw new RuntimeException("Element is not visible for tapping");
        }
        Rectangle rect = element.getRect();

        int centerX = rect.getX() + rect.getWidth() / 2;
        int centerY = rect.getY() + rect.getHeight() / 2;

        performTap(centerX, centerY);
    }

    private void performTap(int x, int y) {
        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
        Sequence tap = new Sequence(finger, 0);

        tap.addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), x, y));
        tap.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
        tap.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

        driver.perform(Collections.singletonList(tap));
    }

    public String getDisplayedText(WebElement element) {
        String text = element.getAttribute("content-desc");
        if (text == null || text.isEmpty()) {
            text = element.getText();
        }
        return text;
    }

    public void submitKeyboardAndroid() {

        Map<String, Object> params = new HashMap<>();
        params.put("action", "search"); // or "done"

        driver.executeScript("mobile: performEditorAction", params);
    }

    public void scrollLeftPanelDownSafe() {

        Dimension size = driver.manage().window().getSize();

        int x = (int) (size.width * 0.25);   //LEFT panel X (safe)

        // 👇 Avoid header & footer
        int startY = (int) (size.height * 0.55);  // ABOVE footer
        int endY   = (int) (size.height * 0.50);  // BELOW header

        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
        Sequence swipe = new Sequence(finger, 1);

        swipe.addAction(finger.createPointerMove(
                Duration.ZERO,
                PointerInput.Origin.viewport(),
                x, startY));

        swipe.addAction(finger.createPointerDown(
                PointerInput.MouseButton.LEFT.asArg()));

        swipe.addAction(finger.createPointerMove(
                Duration.ofMillis(600),
                PointerInput.Origin.viewport(),
                x, endY));

        swipe.addAction(finger.createPointerUp(
                PointerInput.MouseButton.LEFT.asArg()));

        driver.perform(Collections.singletonList(swipe));
    }


}
