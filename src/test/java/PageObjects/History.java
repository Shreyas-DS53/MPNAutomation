package PageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class History extends BasePage {

	public History(WebDriver driver) {
		super(driver);
	}
	By historytablocator = By.xpath("//img[@src=\"../img/History.png\"]");
	By Alergylocator = By.xpath("//button[@id=\"addAllergy\"]//img");
	By Selectallergylookuplocator = By.xpath("(//span[contains(@class,'fa-plus-square-o')])[1]");
	By Createallergybtnlocator = By.xpath("(//img[contains(@class,'pl-1')])[1]");
	By Nametextfieldlocator = By.xpath("//label[normalize-space()='Name']/parent::*//input");
	By saveallergybtnlocator = By.xpath("//button[normalize-space()='Save']");
	By Selectallergylocator = By.xpath("//td[normalize-space()='Pollen Allergy']");
	By okbtnlocator = By.xpath("//button[normalize-space()='OK']");
	By deletebtnlocator = By.xpath("//tr[contains(.,'Pollen Allergy')]//span[contains(@class,'fa-trash')]");
	By confirmkdeletebtnlocator = By.xpath("//button[normalize-space()='Delete']");
	By selecallergylocator = By.xpath("//td[normalize-space()='Pollen Allergy']");
	By saveBtn = By.xpath("//button[contains(.,'Save')]");
	
	
	
	public void CreateAllergy() throws InterruptedException
	{
		safeClick(historytablocator);
		safeClick(Alergylocator);
		safeClick(Selectallergylookuplocator);
		if(isElementPresent(deletebtnlocator))
		{
			safeClick(deletebtnlocator);
			safeClick(confirmkdeletebtnlocator);
			}
	    safeClick(Createallergybtnlocator);
	    safeTypeWithJS(Nametextfieldlocator, "Pollen Allergy");
	    safeClick(saveallergybtnlocator);
	    safeClick(selecallergylocator);
	    safeClick(okbtnlocator);
	    safeClick(saveBtn);
	}
}
