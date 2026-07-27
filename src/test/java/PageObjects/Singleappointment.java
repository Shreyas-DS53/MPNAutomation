package PageObjects;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Singleappointment extends BasePage {

	public Singleappointment(WebDriver driver) {
		super(driver);
		
	}
	@FindBy(xpath="//img[@src='../img/Appoint.png']")WebElement tabappt;
	@FindBy(xpath="//button[@id='addAppointment']//img")WebElement newaptlookup;
	@FindBy(xpath="//button[@class='sf-blue-oval-button ']")WebElement BtnSave;
	@FindBy(xpath="//div[@class='e-dlg-header']")WebElement popupWarning;
	@FindBy(xpath="//button[normalize-space()='OK']")WebElement btnokpopup;
	public void Clicktabappt()
	{
		tabappt.click();
	}
	public void clicknewapptlookup()
	{		
			try {
				wait.until(ExpectedConditions.elementToBeClickable(newaptlookup));
				((JavascriptExecutor) driver).executeScript("arguments[0].click();", newaptlookup);
			} catch  (StaleElementReferenceException e) {
                System.out.println("♻️ Retrying click for " + newaptlookup + " due to stale element...");
                WebElement fresh = driver.findElement(By.xpath("//button[@id='addAppointment']//img"));
                ((JavascriptExecutor) driver).executeScript("arguments[0].click();", fresh);
			}
		
	}
	
	public void clickBtnSave()
	{
		wait.until(ExpectedConditions.elementToBeClickable(BtnSave));
		BtnSave.click();
	}
	public void clickokpopup() {
	    WebDriverWait shortWait = new WebDriverWait(driver, Duration.ofSeconds(3));
	    try {
	        shortWait.until(ExpectedConditions.visibilityOf(popupWarning));
	        wait.until(ExpectedConditions.elementToBeClickable(btnokpopup)).click();
	        System.out.println("✅ Warning popup appeared. Clicked OK.");
	    } catch (TimeoutException e) {
	        System.out.println("⚠️ Warning popup did not appear within 3 seconds.");
	    }
	}
}
	

