package TestCases;

import org.testng.annotations.Test;

import PageObjects.History;
import TestBase.BaseClass;

public class TC_10_HistoryTest extends BaseClass {
	@Test
	public void verifyHistoryFunctionality() throws InterruptedException
	{
		logger.info("Testing History Functionality");
		History hist=new History(driver);
		hist.CreateAllergy();
		logger.info("Created an Allergy in History Tab");
		
	}

}
