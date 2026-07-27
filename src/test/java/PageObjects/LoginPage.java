package PageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class LoginPage extends BasePage{

	public LoginPage(WebDriver driver) {
		super(driver);
	}
	@FindBy(xpath="//input[@id='UserId']") WebElement txtuserName;
	@FindBy(xpath="//input[@id='password']") WebElement txtpassword;
	@FindBy(xpath="//button[@id='next']") WebElement signinButton;
	@FindBy(xpath="//img[@class='logo']") WebElement logo;
	@FindBy(xpath="//span[@title='NalashaaAutomaticReminderTesting']")WebElement tenantname;
	
	String patientName="Smith";
	String patientFullName="John Smith";
	 
	By Globalsearch = By.xpath("(//input[@type='text' and contains(@class,'e-input')])[1]");
	
	By searchname= By.xpath("//span[normalize-space()='" + patientFullName + "']");
	
	By alertstab=By.xpath("//a[@id=\"alets\"]");
	
	public void enterUserName(String user)
	{
		txtuserName.sendKeys(user);
	}
	public void enterPassword(String pass)
	{
		txtpassword.sendKeys(pass);
	}
	public void clickSignIn()
	{
		signinButton.click();
	}
	public boolean validateLogo()
	{
		try {
		wait.until(ExpectedConditions.visibilityOf(logo));
		return logo.isDisplayed();
		}
		catch(Exception e)
		{
			return false;
		}
	}
	public void selectenant()
	{		
		wait.until(ExpectedConditions.visibilityOf(tenantname));
		tenantname.click();
	}
	public void searchPatient()
	{
		wait.until(ExpectedConditions.visibilityOfElementLocated(Globalsearch));
		driver.findElement(Globalsearch).sendKeys(patientName, Keys.ENTER);
		wait.until(ExpectedConditions.visibilityOfElementLocated(searchname));
		driver.findElement(searchname).click();
	}
	}

