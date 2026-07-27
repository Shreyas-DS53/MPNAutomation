package TestBase;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.*;
import java.util.concurrent.ThreadLocalRandom;

import org.apache.commons.io.FileUtils;
import org.apache.commons.lang3.RandomStringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.*;

import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;

import Utilities.ReportManagement;

public class BaseClass {

    public static WebDriver driver;
    public static WebDriverWait wait;
    public Logger logger = LogManager.getLogger(getClass());

    // -------------------------------------------------------------------------
    // 🔄 Common Loaders
    // -------------------------------------------------------------------------
    private final By[] COMMON_LOADERS = new By[]{
            By.cssSelector(".e-spinner-pane"),
            By.cssSelector(".loading-overlay, .overlay"),
            By.cssSelector(".spinner, .loader"),
            By.xpath("//*[contains(@class,'loading') or contains(@class,'overlay') or contains(@class,'spinner')]")
    };

    // -------------------------------------------------------------------------
    // 🧩 Setup and Teardown
    // -------------------------------------------------------------------------
    @BeforeSuite
    public void setup() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().deleteAllCookies();

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        driver.get("https://qa.eclipseehrcloud.net/");
        logger.info("🚀 Browser launched and application opened.");
    }

    @AfterSuite
    public void teardown() {
        if (driver != null) {
            driver.quit();
            logger.info("🛑 Browser closed successfully.");
        }
    }

    // -------------------------------------------------------------------------
    // ⏳ Wait Utility
    // -------------------------------------------------------------------------
    private WebDriverWait getWait(long seconds) {
        return new WebDriverWait(driver, Duration.ofSeconds(seconds));
    }

    // -------------------------------------------------------------------------
    // 📸 Screenshot Utility
    // -------------------------------------------------------------------------
    public String captureScreenshot(String testName) {
        return captureScreenshot(testName, ReportManagement.screenshotRunFolder);
    }

    public String captureScreenshot(String testName, String folderPath) {
        if (driver == null) {
            logger.error("❌ Driver is null! Cannot take screenshot.");
            return null;
        }

        try {
            Thread.sleep(300);

            String timeStamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
            byte[] screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);

            String targetDir = (folderPath != null)
                    ? folderPath
                    : System.getProperty("user.dir") + File.separator + "Screenshots";

            File dir = new File(targetDir);
            if (!dir.exists()) dir.mkdirs();

            String filePath = targetDir + File.separator + testName + "_" + timeStamp + ".png";

            FileUtils.writeByteArrayToFile(new File(filePath), screenshot);

            logger.info("📸 Screenshot saved: " + filePath);

            return filePath.replace("\\", "/");

        } catch (IOException | InterruptedException e) {
            logger.error("Error while saving screenshot: " + e.getMessage());
            Thread.currentThread().interrupt();
        }

        return null;
    }

    // -------------------------------------------------------------------------
    // 🕒 Wait for Loaders
    // -------------------------------------------------------------------------
    public void waitForLoadersToDisappear() {
        try {
            WebDriverWait loaderWait = getWait(30);

            for (By loader : COMMON_LOADERS) {
                List<WebElement> foundLoaders = driver.findElements(loader);

                if (!foundLoaders.isEmpty()) {
                    loaderWait.until(ExpectedConditions.invisibilityOfAllElements(foundLoaders));
                    logger.debug("✅ Loader disappeared: " + loader);
                }
            }

            waitForPageReady();

        } catch (TimeoutException e) {
            logger.warn("⚠️ Loader still visible after timeout (ignored safely).");
        } catch (Exception e) {
            logger.warn("⚠️ Error while waiting for loader: " + e.getMessage());
        }
    }

    // -------------------------------------------------------------------------
    // 🌐 Wait for Page Ready
    // -------------------------------------------------------------------------
    public void waitForPageReady() {
        try {
            getWait(15).until(driver ->
                    ((JavascriptExecutor) driver)
                            .executeScript("return document.readyState")
                            .equals("complete"));
        } catch (Exception e) {
            logger.debug("Page readiness wait skipped or failed silently.");
        }
    }

    // -------------------------------------------------------------------------
    // 🖱️ Safe Click
    // -------------------------------------------------------------------------
    public void safeClick(By locator) {
        int attempts = 0;

        while (attempts < 3) {
            try {
                waitForLoadersToDisappear();

                WebElement element = getWait(15)
                        .until(ExpectedConditions.elementToBeClickable(locator));

                ((JavascriptExecutor) driver)
                        .executeScript("arguments[0].scrollIntoView({block:'center'});", element);

                element.click();

                logger.info("Clicked: " + locator);
                return;

            } catch (StaleElementReferenceException e) {
                logger.warn("Stale element, retrying...");
            } catch (ElementClickInterceptedException e) {
                logger.warn("Click intercepted, retrying...");
            } catch (TimeoutException e) {
                logger.warn("Timeout waiting for click, retrying...");
            }

            attempts++;
        }

        // JS fallback
        try {
            WebElement element = driver.findElement(locator);
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);

            logger.info("Clicked via JS fallback: " + locator);

        } catch (Exception e) {
            logger.error("❌ Unable to click: " + locator, e);
            captureScreenshot("ClickFail_" + locator.toString().replaceAll("[^a-zA-Z0-9]", "_"));
            throw e;
        }
    }

    // -------------------------------------------------------------------------
    // 🔠 Random Data Generators
    // -------------------------------------------------------------------------
    public String createRandomString() {
        return RandomStringUtils.randomAlphabetic(5);
    }

    public String createRandomNumber() {
        return RandomStringUtils.randomNumeric(10);
    }

    public String createRandomDOB() {
        SimpleDateFormat sdf = new SimpleDateFormat("MM/dd/yyyy");

        Calendar start = Calendar.getInstance();
        start.add(Calendar.YEAR, -90);

        Calendar end = Calendar.getInstance();
        end.add(Calendar.YEAR, -18);

        long randomMillis = ThreadLocalRandom.current()
                .nextLong(start.getTimeInMillis(), end.getTimeInMillis());

        return sdf.format(new Date(randomMillis));
       
    }
   
}