package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.time.Duration;

public class HomePage {
    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By fitFormCategory = By.cssSelector("a[href*='/kategori/fit-form']");
    private final By headerLogo = By.cssSelector("nav[role='navigation'] [data-testid='logo'] img[data-testid='main-image']");

    public HomePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(12));
    }

    public boolean isLoaded() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(headerLogo));
        return driver.getTitle() != null && driver.getTitle().toLowerCase().contains("getir");
    }

   public void clickFitForm() {
       WebElement el = wait.until(ExpectedConditions.visibilityOfElementLocated(fitFormCategory));
       ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", el);
       try {
           wait.until(ExpectedConditions.elementToBeClickable(el)).click();
       } catch (ElementClickInterceptedException e) {
           ((JavascriptExecutor) driver).executeScript("arguments[0].click();", el);
       }
       wait.until(ExpectedConditions.urlContains("/kategori/fit-form"));
   }
}
