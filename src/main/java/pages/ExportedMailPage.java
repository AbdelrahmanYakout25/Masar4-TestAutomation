package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ExportedMailPage {
    WebDriver driver;
    Wait<WebDriver> wait;
    public ExportedMailPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    private final By transactionNumber = By.xpath("(//a[@class='badge number'])[1]");

    public String getTransactionNumber (){
        wait.until(d -> d.findElement(transactionNumber).isDisplayed());
        driver.findElement(transactionNumber);
        return driver.findElement(transactionNumber).getText();
    }

}
