package TestCases;

import org.openqa.selenium.Keys;
import org.testng.annotations.Test;

import PageObjects.Addservices;
import TestBase.BaseClass;

public class TC_03AddServicesTest extends BaseClass {
	@Test
	public void ADT() throws InterruptedException
	{
		Addservices As=new Addservices(driver);
		As.clickLedger();
		As.clickaddservicelookup();
		Thread.sleep(4000);
		As.clickclear();
		As.addingservices(" 9110 "+" 11 "+" 97035" + Keys.ENTER);
		Thread.sleep(2000);
		As.clickeditserviceclose();
		As.clicksave();
		As.clickinfoclose();
	}
	

}
