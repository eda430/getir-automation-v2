package base;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.ITestResult;
import org.testng.annotations.*;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;

public class BaseTest {
    protected WebDriver driver;

    @Parameters("browser")
    @BeforeMethod
    public void setUp(@Optional("chrome") String browser) {
        if (browser.equalsIgnoreCase("firefox")) {
            WebDriverManager.firefoxdriver().setup();
            driver = new FirefoxDriver();
        } else {
            WebDriverManager.chromedriver().setup();
            driver = new ChromeDriver();
        }
        driver.manage().timeouts().implicitlyWait(Duration.ZERO);
        driver.manage().window().maximize();
        driver.get("https://getir.com/");

        // Cookie banner varsa kapat
        closeCookieBannerIfPresent();
    }

    @AfterMethod
    public void tearDown(ITestResult result) {
        if (ITestResult.FAILURE == result.getStatus()) {
            takeScreenshot(result.getName());
        }
        if (driver != null) {
            driver.quit();
        }
    }

    private void closeCookieBannerIfPresent() {
        try {
            WebDriverWait w = new WebDriverWait(driver, Duration.ofSeconds(5));
            By acceptAll = By.xpath("//button[contains(.,'Tümünü Kabul Et') or contains(.,'Accept All')]");
            WebElement btn = w.until(ExpectedConditions.elementToBeClickable(acceptAll));
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", btn);
            w.until(ExpectedConditions.invisibilityOf(btn));
        } catch (Exception ignored) { }
    }

    protected void takeScreenshot(String testName) {
        try {
            File dir = new File("target/screenshots");
            if (!dir.exists()) dir.mkdirs();
            String ts = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
            File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            Files.copy(src.toPath(), Paths.get(dir.getPath(), testName + "_" + ts + ".png"));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
