package TestCases;

import org.testng.annotations.Test;

import PageObjects.Conditions;
import TestBase.BaseClass;

public class TC_09_ConditionsTest extends BaseClass {
	@Test
	public void verifyConditionsFunctionality() throws InterruptedException
	{
		logger.info("Testing Conditions Functionality");
		Conditions cond=new Conditions(driver);
		cond.EditCondition();
		logger.info("Edited a condition by adding ICD code");
		}
	@Test
	public void verifyNextConditionFunctionality() throws InterruptedException
	{
		logger.info("Testing Next Condition Functionality");
		Conditions cond=new Conditions(driver);
		cond.CreateNextCondition();
		logger.info("Created a new condition using Next Condition button");
		
	}

}
