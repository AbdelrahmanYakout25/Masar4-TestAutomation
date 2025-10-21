package pages;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class RegistrationsPage {
    WebDriver driver;
    Wait<WebDriver> wait;
    public RegistrationsPage (WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(30));
    }

    private final By secretConfidentialLevel = By.xpath("//div[@class='custom-toggle-wrapper toggleConfidentialNameWrapper']//div[2]//span[1]");
    private final By subjectInput = By.xpath("//textarea[@id='transaction-subject']");
    private final By nextStepButton = By.xpath("//button[@class='next-step btn btn-success ng-star-inserted']");
    private final By attachmentNextStepButton = By.xpath("//button[@class='next-step btn btn-success ng-star-inserted']");
    private final By dropdownButton = By.xpath("//ng-select[@name='selectedDelegateToInternalOrganizations'] //span[@class='ng-arrow-wrapper']");
    private final By orgChoise = By.xpath("//div[@role='option'][4]");
    private final By delegatonButton = By.xpath("//div[@class='action-btns mb-2 ng-star-inserted']//button[@style='padding: 0 40px']");
    private final By transactionNumber = By.xpath("//p[@class='number']");
    private final By masarLogo = By.xpath("//img[@alt='Masar Icon']");
    private final By uploadButton = By.xpath("(//input[@id='uploadFileInput'])[1]");
    private final By attachementFirestPage= By.xpath("//div[@id='rotated-att-img-id']//img");


    public void clickOnSecretConfidentialLevel() {
        wait.until(d -> d.findElement(secretConfidentialLevel).isDisplayed());
        driver.findElement(secretConfidentialLevel).click();
    }

    public void enterTransactionSubject(String subject){
        wait.until(d -> d.findElement(subjectInput).isDisplayed());
        driver.findElement(subjectInput).sendKeys(subject);
    }

    public void clickOnNextButton(){
        wait.until(d -> d.findElement(nextStepButton).isDisplayed());
        driver.findElement(subjectInput).click();
    }

    public void clickOnAttachmentNextStepButton(){
        wait = new FluentWait<>(driver)
                .ignoring(ElementNotInteractableException.class)
                .ignoring(NoSuchElementException.class)
                .ignoring(StaleElementReferenceException.class);

        wait.until(d -> {
            WebElement btn = d.findElement(attachmentNextStepButton);
            if (btn.isDisplayed() && btn.isEnabled()) {
                btn.click();
                return true;
            }
            return false;
        });
    }

    public void openDropdown() {
        wait.until(d -> d.findElement(dropdownButton).isDisplayed());
        driver.findElement(dropdownButton).click();
    }

    public void chooseOrg(){
        wait.until(d -> d.findElement(orgChoise).isDisplayed());
        driver.findElement(orgChoise).click();
    }

    public void clickOnDelegationButton(){
        wait.until(d -> d.findElement(delegatonButton).isDisplayed());
        driver.findElement(delegatonButton).click();
    }

    public String getTransactionNumber(){
        wait.until(d -> d.findElement(transactionNumber).isDisplayed());
        return driver.findElement(transactionNumber).getText();
    }

    public void uploadFile(String filePath) {
        wait.until(d -> d.findElement(uploadButton).isDisplayed());
        driver.findElement(uploadButton).sendKeys(filePath);
    }

    public void getAttachementFirestPage() {
        wait.until(d -> d.findElement(attachementFirestPage).isDisplayed());
        driver.findElement(uploadButton);
    }

    public DashboardPage clickOnGoToDashboardButton(){
        wait.until(d -> d.findElement(masarLogo).isDisplayed());
        driver.findElement(masarLogo).click();
        return new DashboardPage(driver);
    }








    }

