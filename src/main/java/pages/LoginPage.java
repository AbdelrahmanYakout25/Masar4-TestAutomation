package pages;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class LoginPage {
    WebDriver driver;
    Wait<WebDriver> wait;
    public LoginPage (WebDriver driver){
        this.driver  =driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10)); // ⬅️ اضفت التهيئة هنا
    }

    private final By userNameField = By.xpath("//input[@formcontrolname='username']");
    private final By passwordField = By.xpath("//input[@formcontrolname='password']");
    private final By loginButton = By.xpath("//button[@type='submit']");
    private final By errorMessage = By.xpath("//strong[contains(text(), 'خطأ في إسم المستخدم')]");
    private final By langDropDownList = By.id("languageDropdown1");
    private final By enChoice = By.xpath("//a[contains(text(), 'اللغة الانجليزية')]");
    private final By arChoice = By.xpath("//a[contains(text(), ' Arabic Language ')]");
    private final By info = By.xpath(("//div[contains(@class,'group-title-login')]/p[1]"));






    public DashboardPage login (String username, String password){
//        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(d -> d.findElement(userNameField).isDisplayed());
        driver.findElement(userNameField).sendKeys(username);
        wait.until(d -> d.findElement(passwordField).isDisplayed());
        driver.findElement(passwordField).sendKeys(password);
        wait.until(d -> d.findElement(loginButton).isDisplayed());
        driver.findElement(loginButton).click();
        return new DashboardPage(driver);
    }

    public DashboardPage clickOnLoginButton() {
        driver.findElement(loginButton).click();
        return new DashboardPage(driver);
    }

    public String getValidationMassage(){
//        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(d -> d.findElement(errorMessage).isDisplayed());
        return driver.findElement(errorMessage).getText();
    }

    public String changeLang(){
//        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(d -> d.findElement(langDropDownList).isDisplayed());
        driver.findElement(langDropDownList).click();
        wait.until(d -> d.findElement(enChoice).isDisplayed());
        driver.findElement(enChoice).click();
        wait.until(d -> d.findElement(info).isDisplayed());
        return driver.findElement(info).getText();
    }



    }
