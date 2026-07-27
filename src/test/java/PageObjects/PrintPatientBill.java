package PageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class PrintPatientBill extends BasePage {

	public PrintPatientBill(WebDriver driver) {
		super(driver);
		
	}
	@FindBy(xpath="//i[@class='fa fa-print']")
	WebElement btnPrint;
	
	@FindBy(xpath="//span[normalize-space()='Print patient bill']")
	WebElement radiobtnpatientbill;
	
	@FindBy(xpath="//button[normalize-space()='Create/Print']")
	WebElement btncreatePrint;
	
	@FindBy(xpath="//div[contains(@id, '_dialog-content')]//div[@class='col-md-12']")
	WebElement printerpopup;
	
	@FindBy(xpath="//button[normalize-space()='OK']")
	WebElement btnOkPopup;
	
	@FindBy(xpath="(//span[@title='Close'])[1]")
	WebElement btncloseCMS;
	
	@FindBy(xpath="//button[normalize-space()=\"Close\"]")
	WebElement btncloseprintoptionpage;
	
	@FindBy(xpath="//td[@class=\"e-rowcell e-lastrowcell e-templatecell \"]//span[@class=\"e-icons e-frame\"]")
	WebElement chkbill1;
	
	
	
	public void clickPrint() {
		wait.until(ExpectedConditions.visibilityOf(btnPrint));
		btnPrint.click();
	}
	public void selectpatientbill()
	{
		radiobtnpatientbill.click();
	}
	
	public void clickCreatePrint() {
		 wait.until(ExpectedConditions.elementToBeClickable(btncreatePrint));
		 btncreatePrint.click();
		
	}
	public void clickPrinterPopup() {
		printerpopup.click();
		WebElement preview=wait.until(ExpectedConditions
		        .visibilityOfElementLocated(By.xpath("//li[contains(text(),'Preview:Print/Email')]")));
		preview.click();
		btnOkPopup.click();
		}
	
	public void clickCloseCMS(){		
		wait.until(ExpectedConditions.visibilityOf(btncloseCMS));
		btncloseCMS.click();
		}
	
	public void closeprintoptionspage(){
		wait.until(ExpectedConditions.visibilityOf(btncloseprintoptionpage));
		btncloseprintoptionpage.click();
			}
	
	public void Selectbill1(){
		wait.until(ExpectedConditions.invisibilityOfElementLocated(
			    By.xpath("//*[normalize-space(text())='10/9/2025']")));
		chkbill1.click();
		
	}
	
}


