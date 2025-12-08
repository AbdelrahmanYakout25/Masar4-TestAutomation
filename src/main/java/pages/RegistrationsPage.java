package pages;
import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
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
    private final By attachmentNextStepButton = By.xpath("(//button[@class='btn btn-success'])[2]");
    private final By dropdownButtonForOrg = By.xpath("//ng-select[@name='selectedDelegateToInternalOrganizations']");
    private final By dropdownButtonForEmp = By.xpath("//ng-select[@name='selectedDelegateToEmployees']");
    private final By dropdownButtonForExtrnalOrg = By.xpath("//ng-select[@name='selectedDelegateToExternalOrganizations']");
    private final By orgChoise = By.xpath("//div[@role='option'][4]");
    private final By empChoise = By.xpath("//div[@role='option'][2]");
    private final By extrnalOrgChoise = By.xpath("//div[@role='option'][2]");
    private final By delegatonButton = By.xpath("//div[@class='action-btns mb-2 ng-star-inserted']//button[@style='padding: 0 40px']");
    private final By transactionNumber = By.xpath("//p[@class='number']");
    private final By masarLogo = By.xpath("//img[@alt='Masar Icon']");
    private final By uploadButton = By.xpath("(//input[@id='uploadFileInput'])[1]");
    private final By attachementFirestPage= By.xpath("//div[@id='rotated-att-img-id']//img");
    private final By delegateToEmp = By.xpath("//div[@class='selects-referral-button']/div[2]");
    private final By delegateToExport = By.xpath("//div[@class='selects-referral-button']/div[3]");
    private final By sideMenuIcon = By.xpath("//i[@class='fas fa-bars']");
    private final By signatureToggle = By.xpath("(//span[@class='ui-inputswitch-slider'])[2]");
    private final By replyReq = By.xpath("//div[@class='col-lg-4 col-2 mt-2']//input[@role='combobox']");
    private final By replyNotReqChoise = By.xpath("//div[@class='ng-option ng-star-inserted ng-option-marked']");
    private final By administrativeCommunicationIcon = By.xpath("//i[@class='icon-administrative-communication']");
    private final By receivingExportingDelegationsChoice = By.xpath("//a[@href='/administrative-communication/receiving-exporting-delegations']");




    public void clickOnSecretConfidentialLevel() {
        wait.until(d -> d.findElement(secretConfidentialLevel).isDisplayed());
        driver.findElement(secretConfidentialLevel).click();
    }

    public void enterTransactionSubject(String subject){
        wait.until(d -> d.findElement(subjectInput).isDisplayed());
        driver.findElement(subjectInput).sendKeys(subject);
    }

    public void clickOnNextButton(){
//        wait.until(d -> d.findElement(nextStepButton).isDisplayed());
        driver.findElement(nextStepButton).click();
    }

    public void uploadFile(String filePath) {
//        wait.until(d -> d.findElement(uploadButton).isDisplayed());
//        driver.findElement(uploadButton).sendKeys(filePath);
        wait = new FluentWait<>(driver)
                .withTimeout(Duration.ofSeconds(10))
                .pollingEvery(Duration.ofMillis(300))
                .ignoring(ElementNotInteractableException.class)
                .ignoring(NoSuchElementException.class)
                .ignoring(StaleElementReferenceException.class);

        wait.until(d -> {
            d.findElement(uploadButton);
            return true;
        });
        driver.findElement(uploadButton).sendKeys(filePath);
    }

    public void getAttachmentFirestPage() {
        wait.until(d -> d.findElement(attachementFirestPage).isDisplayed());
        driver.findElement(uploadButton);
    }

    public void clickOnAttachmentNextStepButton(){
//        wait = new FluentWait<>(driver)
//                .ignoring(ElementNotInteractableException.class)
//                .ignoring(NoSuchElementException.class)
//                .ignoring(StaleElementReferenceException.class);
//
//        wait.until(d -> {
//            WebElement btn = d.findElement(attachmentNextStepButton);
//            if (btn.isDisplayed() && btn.isEnabled()) {
//                btn.click();
//                return true;
//            }
//            return false;
//        });
//        wait.until(d -> d.findElement(attachmentNextStepButton));
//        driver.findElement(attachmentNextStepButton);
        WebElement element = wait.until(d -> d.findElement(attachmentNextStepButton));;
        Actions actions = new Actions(driver);
        actions.moveToElement(element);
        actions.perform();
        element.click();
//        driver.findElement(attachmentNextStepButton).click();


//        driver.findElement(attachmentNextStepButton);
//        driver.findElement(attachmentNextStepButton).click();

    }

    public void openDropdownFOrOrg() {
        wait.until(d -> d.findElement(dropdownButtonForOrg).isDisplayed());
        driver.findElement(dropdownButtonForOrg).click();
//        wait = new FluentWait<>(driver)
//                .withTimeout(Duration.ofSeconds(10))
//                .pollingEvery(Duration.ofMillis(400))
//                .ignoring(ElementNotInteractableException.class)
//                .ignoring(NoSuchElementException.class)
//                .ignoring(StaleElementReferenceException.class);
//
//        wait.until(d -> {
//            d.findElement(dropdownButton);
//            return true;
//        });
//        driver.findElement(dropdownButton).click();
    }

    public void chooseOrg(){
        wait.until(d -> d.findElement(orgChoise).isDisplayed());
        driver.findElement(orgChoise).click();
    }

    public void chooseDelegateToEmp(){
        wait.until(d -> d.findElement(delegateToEmp).isDisplayed());
        driver.findElement(delegateToEmp).click();
    }

    public void openDropdownFOrEmp() {
        wait.until(d -> d.findElement(dropdownButtonForEmp).isDisplayed());
        driver.findElement(dropdownButtonForEmp).click();
    }

    public void chooseEmp(){
        wait.until(d -> d.findElement(empChoise).isDisplayed());
        driver.findElement(empChoise).click();
    }

    public void chooseDelegateToExport(){
        wait.until(d -> d.findElement(delegateToExport).isDisplayed());
        driver.findElement(delegateToExport).click();
    }

    public void openDropdownFOrExtrnalOrgAndChoose() {
        wait.until(d -> d.findElement(dropdownButtonForExtrnalOrg).isDisplayed());
        driver.findElement(dropdownButtonForExtrnalOrg).click();
        wait.until(d -> d.findElement(extrnalOrgChoise).isDisplayed());
        driver.findElement(extrnalOrgChoise).click();
        driver.findElement(signatureToggle).click();
        driver.findElement(replyReq).click();
        wait.until(d -> d.findElement(replyNotReqChoise).isDisplayed());
        driver.findElement(replyNotReqChoise).click();
    }

    public void clickOnDelegationButton(){
        wait.until(d -> d.findElement(delegatonButton).isDisplayed());
        driver.findElement(delegatonButton).click();
    }

    public String getTransactionNumber(){
//        wait.until(d -> d.findElement(transactionNumber).isDisplayed());
//        return driver.findElement(transactionNumber).getText();
        wait = new FluentWait<>(driver)
                .withTimeout(Duration.ofSeconds(10))
                .pollingEvery(Duration.ofMillis(300))
                .ignoring(ElementNotInteractableException.class)
                .ignoring(NoSuchElementException.class)
                .ignoring(StaleElementReferenceException.class);

        wait.until(d -> {
            d.findElement(transactionNumber).isDisplayed();
            return true;
        });
        return driver.findElement(transactionNumber).getText();
    }

    public DashboardPage clickOnGoToDashboardButton(){
        wait.until(d -> d.findElement(masarLogo).isDisplayed());
        driver.findElement(masarLogo).click();
        return new DashboardPage(driver);
    }

    public void clickOnSideMenu(){

        driver.findElement(sideMenuIcon).click();
    }
    public void hoverOnAdministrativeCommunicationIcon(){
        wait.until(d -> d.findElement(administrativeCommunicationIcon).isDisplayed());
        driver.findElement(administrativeCommunicationIcon);
        WebElement element = driver.findElement(administrativeCommunicationIcon);
        Actions actions = new Actions(driver);
        actions.moveToElement(element).perform();
    }
    public ReceivingExportingDelegationsPage clickOnReceivingExportingDelegations(){
        wait.until(d -> d.findElement(receivingExportingDelegationsChoice).isDisplayed());
        driver.findElement(receivingExportingDelegationsChoice).click();
        return  new ReceivingExportingDelegationsPage(driver);
    }


    public void delegateToOrgAdvanced(String subject){
        wait.until(d -> d.findElement(secretConfidentialLevel).isDisplayed());
        driver.findElement(secretConfidentialLevel).click();

        wait.until(d -> d.findElement(subjectInput).isDisplayed());
        driver.findElement(subjectInput).sendKeys(subject);

        driver.findElement(nextStepButton).click();

        WebElement element = wait.until(d -> d.findElement(attachmentNextStepButton));;
        Actions actions = new Actions(driver);
        actions.moveToElement(element);
        actions.perform();
        element.click();

        wait.until(d -> d.findElement(dropdownButtonForOrg).isDisplayed());
        driver.findElement(dropdownButtonForOrg).click();

        wait.until(d -> d.findElement(orgChoise).isDisplayed());
        driver.findElement(orgChoise).click();

        wait.until(d -> d.findElement(delegatonButton).isDisplayed());
        driver.findElement(delegatonButton).click();

    }








    }

