package SeleniumProject;

import java.time.Duration;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.*;
import org.testng.annotations.*;

public class UrbanClapLocationDemo {

    WebDriver driver;
    WebDriverWait wait;

    @BeforeMethod
    public void setup() {
        ChromeOptions opt = new ChromeOptions();
        opt.addArguments("--disable-notifications", "--start-maximized");
        driver = new ChromeDriver(opt);
        wait = new WebDriverWait(driver, Duration.ofSeconds(25));
    }

    @Test
    public void setLocation() throws Exception {

        driver.get("https://www.urbancompany.com/mumbai");
        Thread.sleep(3000);

        // Click Location Button
        WebElement locationBtn = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//div[@data-key='locationSearch']")
        ));
        locationBtn.click();

        // Type 'Goregaon West'
        WebElement locationInput = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//input[contains(@placeholder,'Search for your location')]")
        ));
        locationInput.sendKeys("Goregaon West");
        Thread.sleep(3000);

        // ✅ Click first suggestion "Goregaon West"
        WebElement firstOption = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//p[contains(text(),'Goregaon West')]")
        ));
        firstOption.click();

        // ✅ Wait for homepage to show new location
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//p[contains(text(),'Goregaon West')]")
        ));

        System.out.println("🎯 Goregaon West selected and homepage loaded!");
        Thread.sleep(5000);
    }


    @AfterMethod
    public void close() {
        driver.quit();
    }
}
