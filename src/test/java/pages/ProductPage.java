package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ProductPage {
    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By productPrice = By.xpath("//span[@type='primary' and (contains(.,'TL') or contains(.,','))]");

    public ProductPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(12));
    }

    public boolean isLoaded(){
        return wait.until(ExpectedConditions.or(
                ExpectedConditions.urlContains("/urun"),
                ExpectedConditions.visibilityOfElementLocated(productPrice)
        )) != null;
    }

    public String getProductPriceNormalized() {
        String raw = wait.until(ExpectedConditions.visibilityOfElementLocated(productPrice)).getText();
        return normalize(raw);
    }

    private String normalize(String p){
        if (p == null) return "";
        return p.replace('\u00A0',' ')
                .replaceAll("[^0-9,\\.]", "")
                .trim();
    }
}
