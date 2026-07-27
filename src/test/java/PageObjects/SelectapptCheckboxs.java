package PageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class SelectapptCheckboxs extends BasePage {

    public SelectapptCheckboxs(WebDriver driver) {
        super(driver);
    }

    // NOTE: These remain POSITIONAL locators (by row/index), same as your original.
    // Risk: after a delete, indices shift under you. Prefer a row-identifier-based
    // locator (e.g. anchored to a date/time cell) once you have a stable column to key off.
    By chkbox1locator = By.xpath("(//tr[contains(@class,'e-row')])[1]//span[contains(@class,'e-frame')]");
    By chkbox2locator = By.xpath("(//tr[contains(@class,'e-row')])[2]//span[contains(@class,'e-frame')]");
    By chkbox3locator = By.xpath("(//tr[contains(@class,'e-row')])[3]//span[contains(@class,'e-frame')]");

    By deletebtnlocator = By.xpath("//i[contains(@class,'fa-trash')]");
    By confirmdeletebtnlocator = By.xpath("//button[normalize-space()='Delete']");

    public void selectFirstCheckbox() {
        safeClick(chkbox1locator);
    }

    public void selectSecondCheckbox() {
        safeClick(chkbox2locator);
    }

    public void selectThirdCheckbox() {
        safeClick(chkbox3locator);
    }

    public void clickDeletebtn() {
        safeClick(deletebtnlocator);
    }

    public void confirmDeletebtn() {
        safeClick(confirmdeletebtnlocator);
    }

    // ---------- Printing appointments ----------

    By appointmenttablocator = By.xpath("//img[@src='../img/Appoint.png']"); // temporary, relative src path is fragile

    By printbtnlocator = By.xpath("//i[contains(@class,'fa-print')]");

    By Startdatepickerlocator = By.xpath("(//input[starts-with(@id,'datepicker-')])[1]");
    By Enddatepickerlocator = By.xpath("(//input[starts-with(@id,'datepicker-')])[2]");

    By clickfinalprintbtnlocator = By.xpath("//button[normalize-space()='Print']");

    // FIX: was an exact @class= match on a Syncfusion dropdown wrapper -> breaks
    // the instant Syncfusion appends a state class (e-popup-open, e-focus, etc).
    By destinationpopup = By.xpath("//div[contains(@class,'e-ddl') and contains(@class,'e-input-group')]");

    By previewpopup = By.xpath("//li[contains(text(),'Preview:Print/Email')]");
    By okbtnlocator = By.xpath("//button[normalize-space()='OK']");
    By closRDLC = By.xpath("(//span[@title='Close'])[1]");

    public void clickPrintbtn() {
        safeClick(printbtnlocator);
    }

    public void selectStartdate() {
        String todayDate = java.time.LocalDate.now()
                .format(java.time.format.DateTimeFormatter.ofPattern("MM/dd/yyyy"));
        safeType(Startdatepickerlocator, todayDate);
    }

    public void selectEnddate() {
        String targetDate = java.time.LocalDate.now().plusMonths(1)
                .format(java.time.format.DateTimeFormatter.ofPattern("MM/dd/yyyy"));
        safeType(Enddatepickerlocator, targetDate);
    }

    public void clickfinalprintbtn() {
        safeClick(clickfinalprintbtnlocator);
    }

       public void selectDestinationPopup() throws InterruptedException {
        safeClick(okbtnlocator);
        Thread.sleep(2000);
        safeClick(closRDLC);
    }
}