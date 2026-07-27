package TestCases;

import org.openqa.selenium.Keys;
import org.testng.annotations.Test;
import PageObjects.Addservices;
import PageObjects.Print;
import TestBase.BaseClass;

public class TC_04PrintTest  extends BaseClass{
	@Test
	public void PCMS() throws InterruptedException {
	    logger.info("Printing CMS");
	    Print pcms = new Print(driver);
	    int numberOfPrints = 2;
	    int patientbill = 2;

	    for (int j = 0; j < patientbill; j++) {

	        if (j == 0) {
	            Thread.sleep(3000);
	            pcms.clickPrint();
	            

	            for (int i = 0; i < numberOfPrints; i++) {
	                Thread.sleep(3000);
	                if (i == 1) {
	                    pcms.clickPrint();
	                    
	                    pcms.selectBill1();
	                }
	                pcms.clickCreatePrint();
	                pcms.clickPrinterPopup();
	                Thread.sleep(5000);
	                pcms.clickCloseCMS();	                
	                pcms.closeprintoptionspage();
	               
	            }
	        }

	        if (j == 1) {
	            Addservices ads = new Addservices(driver);
	            ads.clickLedger();
	            ads.clickaddservicelookup();
	            Thread.sleep(4000);
	            ads.clickclear();
	            ads.addingservices("97010 " + " 97014" + " 97035" + Keys.ENTER);
	            Thread.sleep(2000);
	            ads.clickeditserviceclose();
	            System.out.println("Services added successfully");
	            ads.clicksave();
	            Thread.sleep(3000);
	            pcms.clickPrint();
	            pcms.selectunbill();
	            pcms.selectpatientbill();

	            for (int k = 0; k < numberOfPrints; k++) { // reuse numberOfPrints
	                Thread.sleep(3000);
	                if (k == 1) {
	                    pcms.clickPrint();
	                    pcms.selectpatientbill();
	                    pcms.selectBill1();
	                }
	                pcms.clickCreatePrint();
	                Thread.sleep(5000);
	                pcms.clickCloseCMS();
	                pcms.closeprintoptionspage();
	            }
	        }
	    }
	}
} // single clean closing brace for the method