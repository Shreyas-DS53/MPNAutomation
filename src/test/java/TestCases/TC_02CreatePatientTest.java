package TestCases;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import org.openqa.selenium.By;
import org.testng.annotations.Test;

import PageObjects.CreatePatient;
import TestBase.BaseClass;

public class TC_02CreatePatientTest extends BaseClass {
	
	@Test
	public void CNP()
	{
		logger.info("Creating new patient");
		CreatePatient cnp=new CreatePatient(driver);
		cnp.clickLookup();
		cnp.selectNewPatient();
		String firstName = "Sanity";
        cnp.enterFirstName(firstName);
        String lastName = LocalDateTime.now().format(DateTimeFormatter.ofPattern("Mdyy_hm"));
        cnp.enterLastName(lastName);
        String DOB= createRandomDOB();
        cnp.enterDOB(DOB);
        cnp.clickSave();		
        System.out.println(driver.findElement(By.xpath("//div[contains(text(),'"+firstName+"')]")).getText());
        System.out.println("Patient Created Successfully");
	}
	
	

}
