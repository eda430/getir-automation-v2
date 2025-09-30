package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.math.BigDecimal;
import java.time.Duration;
import java.util.Comparator;
import java.util.List;

public class CategoryPage {
    private final WebDriver driver;
    private final WebDriverWait wait;

    // Alt kategori & grid
    private final By granolaSubcategory = By.xpath(
            "//a[contains(@href,'/kategori/fit-form') and .//span[@data-testid='text' and normalize-space()='Granola']]");
    private final By productCards = By.cssSelector("[data-testid='listing'] [data-testid='card'] > [class*='CardWrapper']:has(a[href*='/urun/']):nth-of-type(2)");
    private final By priceInCard  = By.xpath(".//span[@type='primary' and (contains(.,'TL') or contains(.,','))]");
    private final By linkInCard   = By.cssSelector("a[href]");

    // Sepet:boş state (panel sayfada sabit)
    private final By emptyCartPanel = By.cssSelector("[data-testid='empty']");

    public CategoryPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(12));
    }

    public boolean isLoaded() {
        wait.until(ExpectedConditions.urlContains("/kategori/fit-form"));
        return true;
    }

    // Yalnızca boş paneli doğrulanır
    public boolean isCartEmpty() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(emptyCartPanel)).isDisplayed();
    }

    public void clickGranola() {
        WebElement el = wait.until(ExpectedConditions.elementToBeClickable(granolaSubcategory));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", el);
        el.click();
        wait.until(ExpectedConditions.urlContains("/granola"));
        wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(productCards));
    }

    /** En düşük fiyatlı kartı açar ve listedeki fiyatı normalize string olarak döner. */
    public String openLowestPricedProductAndReturnListPrice() {
        List<WebElement> cards = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(productCards));

        WebElement minCard = cards.stream()
                .min(Comparator.comparing(c -> asDecimal(textOf(c, priceInCard))))
                .orElseThrow(() -> new NoSuchElementException("No product cards found"));

        String listPrice = normalize(textOf(minCard, priceInCard));
        WebElement link = minCard.findElement(linkInCard);
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", link);
        wait.until(ExpectedConditions.elementToBeClickable(link)).click();
        return listPrice;
    }

    private String textOf(WebElement root, By locator) {
        return root.findElement(locator).getText();
    }

    private String normalize(String p){
        if (p == null) return "";
        return p.replace('\u00A0',' ')
                .replaceAll("[^0-9,\\.]", "")
                .trim();
    }

    private BigDecimal asDecimal(String p){
        String s = normalize(p).replace(".", "").replace(",", ".");
        return s.isEmpty() ? BigDecimal.ZERO : new BigDecimal(s);
    }
}
