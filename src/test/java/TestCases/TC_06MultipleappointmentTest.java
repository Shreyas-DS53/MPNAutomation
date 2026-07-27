package TestCases;

import org.testng.annotations.Test;

import PageObjects.Multipleappointment;
import TestBase.BaseClass;

public class TC_06MultipleappointmentTest extends BaseClass {
	@Test
	public void verifymultipleappointments() throws InterruptedException
	{
		logger.info("creating multiple appoinmtments");
		Multipleappointment MA=new Multipleappointment(driver);
		MA.Clickmultiapt();
		MA.selectweekdays();
		MA.selectDate();
		MA.clickOverridecheckbox();
		MA.clicksave();
		
	}

}
