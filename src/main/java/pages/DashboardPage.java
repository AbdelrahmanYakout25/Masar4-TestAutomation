package pages;
import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class DashboardPage {
    WebDriver driver;
    Wait<WebDriver> wait;


    public DashboardPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    private final By masarLogo = By.xpath("//img[@alt='Masar Icon']");
    private final By registrationsIcon = By.xpath("//i[@class='icon-registrations']");
    private final By transactionRegisterationChoice =By.xpath("//a[@href='/registrations/transaction-registration']");
    private final By outboxTab = By.xpath("//*[@id=\"__Outbox\"]");
    private final By transactionNumberInDashboard = By.xpath("(//a[@class='badge number ng-star-inserted'])[1]");


    public boolean assertOnLogo(){
        wait.until(d -> d.findElement(masarLogo).isDisplayed());
        driver.findElement(masarLogo);
        return true;
    }

    public void hoverOnRegistratinsIcon(){
        wait.until(d -> d.findElement(registrationsIcon).isDisplayed());
        driver.findElement(registrationsIcon);
        WebElement element = driver.findElement(registrationsIcon);
        Actions actions = new Actions(driver);
        actions.moveToElement(element).perform();
    }

    public void clickOnOutboxTab (){
        wait.until(d -> d.findElement(outboxTab).isDisplayed());
        driver.findElement(outboxTab).click();
    }

    public String getTransactionNumber (){
        wait.until(d -> d.findElement(transactionNumberInDashboard).isDisplayed());
        driver.findElement(transactionNumberInDashboard);
        return driver.findElement(transactionNumberInDashboard).getText();
    }

    public RegistrationsPage clickOnTransactionRegistration(){
        wait.until(d -> d.findElement(transactionRegisterationChoice).isDisplayed());
        driver.findElement(transactionRegisterationChoice).click();
        return  new RegistrationsPage(driver);
    }







}
