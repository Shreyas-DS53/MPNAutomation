package TestCases;

import org.testng.annotations.Test;

import PageObjects.Databasetables;
import TestBase.BaseClass;

public class TC_11_Databasetables_alerts extends BaseClass {
	@Test	
	public void verifyAlertsTab() throws InterruptedException {
		logger.info("Verifying the Alerts tab in Database Tables...");
		
		
		 Databasetables dbTables = new Databasetables(driver);
		
		 dbTables.clickAlertsTab();	
				
		logger.info("Alerts tab verification completed.");
	}

}
