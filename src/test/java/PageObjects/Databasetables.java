package PageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.interactions.Actions;

public class Databasetables extends BasePage{

	public Databasetables(WebDriver driver) {
		super(driver);
		}

	By Settingslocator=By.xpath("//a[@id=\"settings\"]");
	By DatabaseTableslocator=By.xpath("//a[@id=\"databasetablesmenu\"]");
	By clicksavebtnlocator=By.xpath("//button[normalize-space()='Save']");
	
	//For alerts
	By alertstab=By.xpath("//a[@id=\"alets\"]");
	By alertlookuplocator=By.xpath("//button[@id=\"AddNewAlert\"]//img");
	By calenderlocator=By.xpath("//input[@id='EffectiveDate']/following-sibling::span[contains(@class,'e-date-icon')]");	
	By alertdescriptionlocator=By.xpath("//textarea[contains(@id,'textbox')]");
	String alertdescription="Alert"+CreateTodaydateandtime()+"";
	By Editalertlocator=By.xpath("//td[contains(@class,'e-rowcell')][contains(., '"+alertdescription+"')]");
	By currentlyactivelocator=By.xpath("//div[@class='e-checkbox-wrapper e-wrapper e-pointer-event e-primary']//span[@class='e-icons e-frame']");
		
	public void clickAlertsTab() throws InterruptedException 
	{
		Actions actions = new Actions(driver);
		safeClick(Settingslocator);
		actions.moveToElement(driver.findElement(DatabaseTableslocator)).perform();		
		safeClick(alertstab);
		safeClick(alertlookuplocator);
		safeTypeWithJS(alertdescriptionlocator, alertdescription);
		safeClick(clicksavebtnlocator);
		
		//Edit alert process
		doubleClick(Editalertlocator);
		safeClick(currentlyactivelocator);
		safeClick(clicksavebtnlocator);			
	    Thread.sleep(5000); // Wait for the Alerts tab to load
		}
	
	
	//For appointment type
	By appointmenttypelookuplocator=By.xpath("//a[@id='appointmenttypes']");
	By appointmenttypelookupaddnewlocator=By.xpath("//button[@id='AddNewAppointmentType']//img");
	By AddDescriptionlocator=By.xpath("//input[@id='Problem']");
	By Inactivecheckboxlocator=By.xpath("//div[@class='e-checkbox-wrapper e-wrapper e-pointer-event']//span[@class='e-icons e-frame']");
    String appttypedescription="Apptype"+CreateTodaydateandtime()+"";	
    By Editappttypelocator=By.xpath("//td[contains(@class,'e-rowcell')][contains(., '"+appttypedescription+"')]");
}
