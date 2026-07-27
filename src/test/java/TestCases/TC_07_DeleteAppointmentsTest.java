package TestCases;

import org.testng.annotations.Test;

import PageObjects.SelectapptCheckboxs;
import TestBase.BaseClass;

public class TC_07_DeleteAppointmentsTest extends BaseClass {
	@Test
	public void verifydeleteappointments() throws InterruptedException
	{
		logger.info("deleting appointments");
		SelectapptCheckboxs SAC=new SelectapptCheckboxs(driver);
			SAC.selectFirstCheckbox();
			SAC.selectSecondCheckbox();
			SAC.selectThirdCheckbox();
			SAC.clickDeletebtn();
			SAC.confirmDeletebtn();	
			logger.info("Printing appointments");
			SAC.clickPrintbtn();
			SAC.selectStartdate();
			SAC.selectEnddate();
			SAC.clickfinalprintbtn();
			SAC.selectDestinationPopup();
			
					
			
	}
}
