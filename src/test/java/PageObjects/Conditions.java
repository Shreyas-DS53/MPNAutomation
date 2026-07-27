package PageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class Conditions extends BasePage {

	public Conditions(WebDriver driver) {
		super(driver);
	}
	By conditionstablocator = By.xpath("//img[@src=\"../img/Condition.png\"]");
	By Editconditionlocator = By.xpath("(//i[contains(@class,'fa-pencil')])[2]");
	By AddICDlookuplocator = By.xpath("//button[@id=\"AddIcd\"]//img");
	By SelectICDlocator = By.xpath("//td[normalize-space()='A00']");
	By OKbtnlocator = By.xpath("//button[normalize-space()=\"OK\"]");
	By Okbtnlocator2 = By.xpath("//button[@class=\"e-control e-btn e-lib e-flat sf-blue-oval-button \"][normalize-space()=\"OK\"]");
    By savebtnlocator = By.xpath("//button[normalize-space()='Save']");
    By Nextconditionbtnlocator = By.xpath("//button[normalize-space()=\"Next Condition\"]");
    By Yesbtnlocator = By.xpath("//button[normalize-space()=\"Yes\"]");
    //By savemychangesbtnlocator = By.xpath("//button[normalize-space()=\"Save My\"]");
    By savemychangesbtnlocator = By.xpath("//button[normalize-space()=\"Save My Changes\"]");
    public void EditCondition() throws InterruptedException
	{
		safeClick(conditionstablocator);
		safeClick(Editconditionlocator);
		safeClick(AddICDlookuplocator);
		safeClick(SelectICDlocator);
		safeClick(OKbtnlocator);
		Thread.sleep(1000);
		safeClick(Okbtnlocator2);
		Thread.sleep(1000);
		safeClick(savebtnlocator);
		safeClick(savemychangesbtnlocator);
	}
    public void CreateNextCondition() throws InterruptedException
	{
		safeClick(Nextconditionbtnlocator);
		safeClick(Yesbtnlocator);
		safeClick(OKbtnlocator);
		safeClick(AddICDlookuplocator);
		safeClick(SelectICDlocator);
		safeClick(OKbtnlocator);
		safeClick(Okbtnlocator2);
		safeClick(savebtnlocator);
		
	}
 }
