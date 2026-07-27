package PageObjects;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.List;

import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.*;

public class BasePage {
    protected WebDriver driver;
    protected WebDriverWait wait;

    // Common loaders for Syncfusion + generic overlays
    private final By[] COMMON_LOADERS = {
        By.cssSelector(".e-spinner-pane"),
        By.cssSelector(".loading-overlay, .overlay"),
        By.cssSelector(".spinner, .loader"),
        By.xpath("//*[contains(@class,'loading') or contains(@class,'spinner')]")
    };

    public BasePage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    protected WebDriverWait getWait(int seconds) {
        return new WebDriverWait(driver, Duration.ofSeconds(seconds));
    }

    public void safeClick(By locator) {
        int attempts = 0;

        while (attempts < 30) {
            try {
                WebElement element = new WebDriverWait(driver, Duration.ofSeconds(15))
                        .until(ExpectedConditions.presenceOfElementLocated(locator));

                ((JavascriptExecutor) driver).executeScript(
                        "arguments[0].scrollIntoView({block:'center'});", element);

                ((JavascriptExecutor) driver).executeScript(
                        "arguments[0].click();", element);

                return;

            } catch (StaleElementReferenceException | ElementClickInterceptedException e) {
                attempts++;
            }
        }

        throw new RuntimeException("❌ Unable to click element after retries: " + locator);
    }

    public void safeType(By locator, String value) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
        WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        element.clear();
        element.sendKeys(value);
    }

    protected void waitForLoadersToDisappear() {
        try {
            for (By loader : COMMON_LOADERS) {
                List<WebElement> loaders = driver.findElements(loader);
                if (!loaders.isEmpty()) {
                    getWait(10).until(ExpectedConditions.invisibilityOfAllElements(loaders));
                }
            }
        } catch (TimeoutException e) {
            System.out.println("⚠️ Some loaders persist (safe to continue)");
        }
    }

    protected void safeSendKeys(WebElement element, String text) {
        waitForLoadersToDisappear();
        getWait(10).until(ExpectedConditions.visibilityOf(element));
        element.clear();
        element.sendKeys(text);
    }

    public void clickIfVisible(By locator, int timeoutSeconds) {
        try {
            WebDriverWait shortWait = new WebDriverWait(driver, Duration.ofSeconds(timeoutSeconds));
            WebElement element = shortWait.until(
                    ExpectedConditions.visibilityOfElementLocated(locator));
            if (element.isDisplayed()) {
                shortWait.until(ExpectedConditions.elementToBeClickable(locator)).click();
            }
        } catch (Exception e) {
            // silent fail
        }
    }

    // ✅ NEW — Check if element exists in DOM
    public boolean isElementPresent(By locator) {
        return driver.findElements(locator).size() > 0;
    }

    // ✅ NEW — Check if element exists AND is visible
    public boolean isElementVisible(By locator) {
        try {
            return driver.findElement(locator).isDisplayed();
        } catch (NoSuchElementException e) {
            return false;
        }
    }

    // ✅ NEW — Check with short wait (handles slow-loading elements)
    public boolean isElementPresent(By locator, int timeoutSeconds) {
        try {
            new WebDriverWait(driver, Duration.ofSeconds(timeoutSeconds))
                .until(ExpectedConditions.visibilityOfElementLocated(locator));
            return true;
        } catch (TimeoutException e) {
            return false;
        }
    }
    public void safeTypeWithJS(By locator, String value) {
        waitForLoadersToDisappear();

        WebElement element = wait.until(ExpectedConditions.elementToBeClickable(locator));

        JavascriptExecutor js = (JavascriptExecutor) driver;

        // focus the field
        element.click();

        // set value using JS
        js.executeScript("arguments[0].value = arguments[1];", element, value);

        // trigger events (important for Angular/React)
        js.executeScript(
            "arguments[0].dispatchEvent(new Event('input', { bubbles: true }));",
            element
        );
        js.executeScript(
            "arguments[0].dispatchEvent(new Event('change', { bubbles: true }));",
            element
        );

        // wait until value is actually set
        wait.until(ExpectedConditions.attributeToBe(element, "value", value));
    }
    public String CreateTodaydateandtime() {
		SimpleDateFormat sdf = new SimpleDateFormat("MM/dd/yyyy HH:mm:ss");
		return sdf.format(new Date());
    }
    public void doubleClick(By locator) {
        WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        Actions actions = new Actions(driver);
        actions.moveToElement(element).doubleClick().build().perform();
    }
}