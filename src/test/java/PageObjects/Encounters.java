package PageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class Encounters extends BasePage {

    public Encounters(WebDriver driver) {
        super(driver);
    }

    // Locators
    By encounterstablocator         = By.xpath("//img[@src='../img/Encounters.png']");
    By FullBodyTemplocator          = By.xpath("//div[@class='tab-content-tree ']//div[contains(text(),'Full Body')]");
    By FreeformFullBodylocator      = By.xpath("//div[@id=\"FullBodyFullBodySubjectiveFreeForm\"]//i[@class=\"fa fa-plus-square-o\"]");
    By Insertstoredphraseslocator   = By.xpath("//button[normalize-space()=\"Insert Stored Phrase\"]");
    By SelectfirstRowInstoredphraseslocator = By.xpath("(//td[contains(@aria-label,'template cell')]//div)[1]");
    By Freeformtextfieldlocator     = By.xpath("(//input[contains(@id,'textbox-')])[3]");
    By Savebtnlocator               = By.xpath("//button[normalize-space()='Save']");
    By Newencounterbtnlocator       = By.xpath("//button[@id='NextNewEncounterButton']");
    By useBlanklocator              = By.xpath("//button[normalize-space()='Use blank']");
    By Deleteencounterbtnlocator    = By.xpath("//button[@id='DeleteEncounterButton']");
    By TypeYestextfield             = By.xpath("//div[contains(@class,\"modal\") or contains(@class,\"dialog\")]//input[@type=\"text\"]");
    By confirmDeletebtnlocator      = By.xpath("//button[normalize-space()='Delete']");
    By FreeformclickOKlocator       = By.xpath("//button[normalize-space()='OK']");
    By encounterPrintbtnlocator     = By.xpath("//button[@id='EncPrintButton']");
    By Clickprintbtnlocator         = By.xpath("//button[contains(text(),\"Print\")]");
    By closeprintpagelocator        = By.xpath("(//span[@title='Close'])[1]");
    By footerlocator                = By.xpath("//div[@class=\"e-footer-content\"]");

    public void CreateEncounter() {
        safeClick(encounterstablocator);
        safeClick(FullBodyTemplocator);
        safeClick(Freeformtextfieldlocator);
        safeType(Freeformtextfieldlocator, "Patient is recovering well.");
        safeClick(Savebtnlocator);
    }

    public void CreateNewBlankEncounter() {
        safeClick(Newencounterbtnlocator);
        safeClick(useBlanklocator);
        safeClick(FullBodyTemplocator);
        safeClick(FreeformFullBodylocator);
        safeClick(Freeformtextfieldlocator);
        safeType(Freeformtextfieldlocator, "New blank encounter created.");
        safeClick(FreeformclickOKlocator);
        safeClick(Savebtnlocator);
    }

    public void DeleteEncounter() throws InterruptedException {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        JavascriptExecutor js = (JavascriptExecutor) driver;

         safeClick(Deleteencounterbtnlocator);

         WebElement confirmInput = wait.until(
            ExpectedConditions.visibilityOfElementLocated(TypeYestextfield)
        );

        // Step 3: Click to focus the field
        confirmInput.click();
        Thread.sleep(300);

        // Step 4: Set value via JS + fire events (app needs this to enable Delete button)
        js.executeScript("arguments[0].value = 'YES';", confirmInput);
        js.executeScript(
            "arguments[0].dispatchEvent(new Event('input', { bubbles: true }));",
            confirmInput
        );
        js.executeScript(
            "arguments[0].dispatchEvent(new Event('change', { bubbles: true }));",
            confirmInput
        );

        // Step 5: Verify value was set correctly
        String enteredValue = confirmInput.getAttribute("value");
        System.out.println("✅ Value in field: " + enteredValue);

        // Step 6: Wait for Delete button to become clickable and click
        Thread.sleep(500);
        WebElement deleteBtn = wait.until(
            ExpectedConditions.elementToBeClickable(confirmDeletebtnlocator)
        );
        deleteBtn.click();
        System.out.println("✅ Encounter deleted successfully.");
    }

    public void PrintEncounter() throws InterruptedException {
    	    Thread.sleep(2000);    	
        safeClick(encounterPrintbtnlocator);
        safeClick(Clickprintbtnlocator);
        Thread.sleep(4000);
        safeClick(closeprintpagelocator);
    }
}