package PageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class Print extends BasePage {

    public Print(WebDriver driver) {
        super(driver);
    }

    @FindBy(xpath = "//i[@class='fa fa-print']")
    private WebElement btnPrint;

    @FindBy(xpath = "//span[normalize-space()='Print patient bill']")
    private WebElement radiobtnpatientbill;

    @FindBy(xpath = "//button[contains(text(),'Print')]")
    private WebElement btncreatePrint;

    @FindBy(xpath = "//div[contains(@id, '_dialog-content')]//div[@class='col-md-12']")
    private WebElement printerpopup;

    @FindBy(xpath = "//button[normalize-space()='OK']")
    private WebElement btnOkPopup;

    //@FindBy(xpath = "(//span[@title='Close'])[1]")
    //private WebElement btncloseCMS;
    By btncloseCMS = By.xpath("(//span[@title='Close'])[1]");

    @FindBy(xpath = "//span[@title='Unbilled Services']")
    private WebElement chkunbill;

   // @FindBy(xpath = "//tr[td[contains(.,'1 is open')]]//span[contains(@class,'e-frame')]")
 //   private WebElement chkbill1;
    By chkbill1 = By.xpath("//tr[td[contains(.,'1 is open')]]//span[contains(@class,'e-frame')]");

    private final By btncloseprintoptionpage = By.xpath("//button[contains(text(),'Close')]");

    public void clickPrint() {
        wait.until(ExpectedConditions.elementToBeClickable(btnPrint));
        btnPrint.click();
    }

    public void clickCreatePrint() {
        wait.until(ExpectedConditions.elementToBeClickable(btncreatePrint));
        btncreatePrint.click();
    }

    public void clickPrinterPopup() {
        wait.until(ExpectedConditions.elementToBeClickable(printerpopup));
        printerpopup.click();
        WebElement preview = wait.until(ExpectedConditions
            .visibilityOfElementLocated(By.xpath("//li[contains(text(),'Preview:Print/Email')]")));
        preview.click();
        wait.until(ExpectedConditions.elementToBeClickable(btnOkPopup));
        btnOkPopup.click();
    }

    public void selectunbill() {
        wait.until(ExpectedConditions.elementToBeClickable(chkunbill));
        chkunbill.click();
    }

    public void selectpatientbill() {
        wait.until(ExpectedConditions.elementToBeClickable(radiobtnpatientbill));
        radiobtnpatientbill.click();
    }

    public void clickCloseCMS() {
        	safeClick(btncloseCMS);
      
    }

    public void closeprintoptionspage() {
        safeClick(btncloseprintoptionpage);
        }

    public void selectBill1() { 
        safeClick(chkbill1);
    	
    	
    }
}