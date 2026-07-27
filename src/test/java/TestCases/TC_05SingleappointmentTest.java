package TestCases;

import org.testng.annotations.Test;

import PageObjects.Singleappointment;
import TestBase.BaseClass;

public class TC_05SingleappointmentTest extends BaseClass{
	@Test
	public void Singleappoitnment() throws InterruptedException
	{
		logger.info("Creating new appointment");
		Singleappointment SA=new Singleappointment(driver);
		SA.Clicktabappt();
		SA.clicknewapptlookup();
		SA.clickBtnSave();
		SA.clickokpopup();
		
	}

}
