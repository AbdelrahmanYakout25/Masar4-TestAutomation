package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ReceivingExportingDelegationsPage {
    WebDriver driver;
    Wait<WebDriver> wait;
    public ReceivingExportingDelegationsPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    private final By acceptIcon = By.xpath("(//i[@class='icon-accept'])[1]");
    private final By sideMenuIcon = By.xpath("//i[@class='fas fa-bars']");
    private final By exportedMailChoice = By.xpath("//a[@href='/administrative-communication/exported-mail']");
    private final By administrativeCommunicationIcon = By.xpath("//i[@class='icon-administrative-communication']");


    public void acceptExport(){
        wait.until(d -> d.findElement(acceptIcon).isDisplayed());
        driver.findElement(acceptIcon).click();
    }

    public void clickOnSideMenu(){
        wait.until(d -> d.findElement(sideMenuIcon).isEnabled());
        driver.findElement(sideMenuIcon).click();
    }

    public void hoverOnAdministrativeCommunicationIcon(){
        wait.until(d -> d.findElement(administrativeCommunicationIcon).isDisplayed());
        driver.findElement(administrativeCommunicationIcon);
        WebElement element = driver.findElement(administrativeCommunicationIcon);
        Actions actions = new Actions(driver);
        actions.moveToElement(element).perform();
    }

    public ExportedMailPage clickOnExportedMail(){
        wait.until(d -> d.findElement(exportedMailChoice).isDisplayed());
        driver.findElement(exportedMailChoice).click();
        return  new ExportedMailPage(driver);
    }



}

