package PageObjects;

import java.time.Duration;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
public class Multipleappointment extends BasePage {
	public Multipleappointment(WebDriver driver)
	{
		super(driver);
	}
	//  @FindBy(xpath = "//img[@class='w-15']")
	  //  WebElement btnMultiaptment;
	
	   @FindBy(xpath = "//img[@class='wwww']")
	     WebElement btnMultiaptment;

	    @FindBy(xpath = "//span[contains(@class, 'e-range-icon')]")
	    WebElement Btncallender;
	        
	    @FindBy(xpath="//button[normalize-space()='Apply']")
	    WebElement btncallenderapply;

	    @FindBy(xpath = "//button[@type='submit']")
	    WebElement btnsave;
	   // @FindBy(xpath = "//div[contains(@class,'col-md-6')]//span[contains(@class,'e-frame')]")
	   By Overridecheckbox = By.xpath("//div[contains(@class,'col-md-6')]//span[contains(@class,'e-frame')]");

	    // ✅ Dynamic XPath locator for weekdays
	    private By weekdayCheckbox(String day) {
	        return By.xpath("//span[normalize-space(text())='" + day + "']/preceding-sibling::span[contains(@class,'e-frame')]");
	    }

	    public void Clickmultiapt() {
	        wait.until(ExpectedConditions.visibilityOf(btnMultiaptment));
	        btnMultiaptment.click();
	    }
	    public void clickOverridecheckbox() throws InterruptedException {
	     safeClick(Overridecheckbox);
	    }

	    public void selectweekdays() {
	        String[] days = {"Monday", "Tuesday", "Wednesday", "Thursday", "Friday", "Saturday", "Sunday"};

	        for (String day : days) {
	            try {
	                By checkboxLocator = weekdayCheckbox(day);
	                WebElement checkbox = new WebDriverWait(driver, Duration.ofSeconds(10))
	                        .until(ExpectedConditions.presenceOfElementLocated(checkboxLocator));

	                ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", checkbox);
	                ((JavascriptExecutor) driver).executeScript("arguments[0].click();", checkbox);

	                System.out.println("✅ Clicked on: " + day);
	                Thread.sleep(300); // small delay to allow Syncfusion re-render
	            } catch (StaleElementReferenceException e) {
	                System.out.println("♻️ Retrying click for " + day + " due to stale element...");
	                WebElement fresh = driver.findElement(weekdayCheckbox(day));
	                ((JavascriptExecutor) driver).executeScript("arguments[0].click();", fresh);
	            } catch (Exception e) {
	                System.out.println("⚠️ Could not click on " + day + ": " + e.getMessage());
	            }
	        }
	    }
	              
      	    public void selectDate() {
	        wait.until(ExpectedConditions.visibilityOf(Btncallender));
	        Btncallender.click();

	        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("EEEE, MMMM d, yyyy", Locale.ENGLISH);
	        LocalDate today = LocalDate.now();
	        String formattedDate = today.format(formatter);

	        By fromDateLocator = By.xpath("//span[@title='" + formattedDate + "']");
	        wait.until(ExpectedConditions.elementToBeClickable(fromDateLocator));
	        safeClick(fromDateLocator);

	        // Navigate calendar to next month BEFORE looking for next month's date
	        By nextMonthBtn = By.xpath("//button[contains(@class,'e-next')]"); // adjust to actual Syncfusion class
	        wait.until(ExpectedConditions.elementToBeClickable(nextMonthBtn));
	        safeClick(nextMonthBtn);

	        LocalDate nextMonth = today.plusMonths(1);
	        String toDateFormatted = nextMonth.format(formatter);
	        By toDateLocator = By.xpath("//span[@title='" + toDateFormatted + "']");
	        wait.until(ExpectedConditions.visibilityOfElementLocated(toDateLocator));
	        safeClick(toDateLocator);

	        wait.until(ExpectedConditions.elementToBeClickable(btncallenderapply));
	        btncallenderapply.click();
	    }

	    public void clicksave() {
	        wait.until(ExpectedConditions.elementToBeClickable(btnsave));
	        btnsave.click();
	    }
	}
