package PageObjects;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.By;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class CreatePatient extends BasePage {

    public CreatePatient(WebDriver driver) {
        super(driver);
    }

    @FindBy(xpath = "//img[@src='../img/Plus.svg']")
    WebElement btnlookup;

    @FindBy(xpath = "//label[contains(.,'Add new patient')]")
    WebElement optnnewPatient;

    @FindBy(xpath = "//input[@id='m_patientInfoDTO.FirstName']")
    WebElement txtFirstName;

    @FindBy(xpath = "//input[@id='m_patientInfoDTO.LastName']")
    WebElement txtLastName;
    
    By txtDOBLocator = By.xpath("(//input[contains(@id,'mask-')])[1]");

    @FindBy(xpath = "(//input[contains(@id,'mask-')])[1]")
    WebElement txtDOB;

    @FindBy(xpath = "//button[@type='submit']")
    WebElement btnSave;
    

    public void clickLookup() {

        wait.until(ExpectedConditions.visibilityOf(btnlookup));

        ((JavascriptExecutor) driver)
                .executeScript("arguments[0].scrollIntoView({block:'center'});",
                        btnlookup);

        wait.until(ExpectedConditions.elementToBeClickable(btnlookup));

        try {
            btnlookup.click();
        } catch (ElementClickInterceptedException e) {

            ((JavascriptExecutor) driver)
                    .executeScript("arguments[0].click();", btnlookup);
        }
    }

    public void selectNewPatient() {
        wait.until(ExpectedConditions.elementToBeClickable(optnnewPatient))
                .click();
    }

    public void enterFirstName(String fname) {
        wait.until(ExpectedConditions.visibilityOf(txtFirstName))
                .sendKeys(fname);
    }

    public void enterLastName(String lname) {
        wait.until(ExpectedConditions.visibilityOf(txtLastName))
                .sendKeys(lname);
    }

    public void enterDOB(String dob) {
   
                safeTypeWithJS(txtDOBLocator, dob);
    }

    public void clickSave() {
        wait.until(ExpectedConditions.elementToBeClickable(btnSave))
                .click();
    }
}