package TestCases;

import org.testng.annotations.Test;

import PageObjects.Encounters;
import TestBase.BaseClass;

public class TC_08_EncountersTest extends BaseClass {
	
	@Test
	public void verifyEncountersFunctionality() throws InterruptedException
	{
		logger.info("Testing Encounters Functionality");
		Encounters enc=new Encounters(driver);
		enc.CreateEncounter();
		logger.info("Created Encounter using template and stored phrases");
		Thread.sleep(2000);
		enc.CreateNewBlankEncounter();
		logger.info("Created New Blank Encounter");
		Thread.sleep(2000);
		enc.DeleteEncounter();
		logger.info("Deleted an Encounter");
		enc.PrintEncounter();
		logger.info("Printed an Encounter");
	}
	
	
	

}
