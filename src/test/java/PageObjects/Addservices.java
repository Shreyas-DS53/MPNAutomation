package PageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class Addservices extends BasePage {

	public Addservices(WebDriver driver) 
	{
		super(driver);
		
	}
	@FindBy(xpath="//div[@class='circle-image green-bg']")
	WebElement tabledger;
	
	@FindBy(xpath="//i[@class='fa fa-plus-circle']")
	WebElement btnaddservicelookup;
	
	@FindBy(xpath="//button[normalize-space()='Clear']")
	WebElement btnclear;
	
	@FindBy(xpath="//input[contains(@placeholder, 'office code')]")
	WebElement txtaddservice;
	
	@FindBy(xpath="//button[normalize-space()='Save / Close']")
	WebElement btnsave;
	
	@FindBy(xpath="//div[contains(@class,'modal-header')]")
	WebElement infoheader;
	
	@FindBy(xpath="//button[contains(text(),\"Close\")]")
	WebElement infoclose;
	
	@FindBy(xpath="//h4[starts-with(normalize-space(text()), 'Edit Service')]")
	WebElement editserviceheader;	
	
	@FindBy(xpath="//button[contains(text(),'Cancel')]")
	WebElement editservicecancel;
	
	public void clickLedger() {
	        wait.until(ExpectedConditions.visibilityOf(tabledger));
	        tabledger.click();
	    }

    public void clickaddservicelookup() {
	        wait.until(ExpectedConditions.visibilityOf(btnaddservicelookup));
	        btnaddservicelookup.click();
	    }
	public void clickclear()
	{
		
		if (wait.until(ExpectedConditions.visibilityOf(btnclear))!=null)
				btnclear.click();
	}
	public void addingservices(String servicecodes) {
	        wait.until(ExpectedConditions.visibilityOf(txtaddservice));
	        txtaddservice.sendKeys(servicecodes);
	    }

	public void clicksave() {
	        wait.until(ExpectedConditions.visibilityOf(btnsave));
	        btnsave.click();
	    }
	public void clickinfoclose() 
	{
	    By closeBtn = By.xpath("//button[contains(text(),'Close')]");
	    clickIfVisible(closeBtn, 10);            
	}
			
	public void clickeditserviceclose() {
	    By cancelBtn = By.xpath("//button[contains(text(),'Cancel')]");
	    clickIfVisible(cancelBtn, 10);            
	}
		    
	
}

