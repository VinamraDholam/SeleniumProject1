package SeleniumProject;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.*;
import org.testng.annotations.*;

public class UrbanClapSalonBooking {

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
    public void bookSalonService() throws Exception {

    	driver.get("https://www.urbancompany.com/mumbai");
        Thread.sleep(3000);

        //  Click on Location
        WebElement locationBtn = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//div[@data-key='locationSearch']")));
        locationBtn.click();

        //  Enter Location 
        WebElement locationInput = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//input[contains(@placeholder,'Search')]")
        ));
        locationInput.sendKeys("Goregaon West");


        // Select 1st suggestion from drop-down
        WebElement firstOption = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//p[contains(text(),'Goregaon West')]")));
        firstOption.click();

        Thread.sleep(3000);

        //  Click on search box for services
        driver.findElement(By.id("menuSearchColumn")).click();

        // Type service name
        WebElement searchInput = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//input[contains(@placeholder,'Search')]")));
        searchInput.sendKeys("Massage for men");
        Thread.sleep(3500);

        //  Select "Ayurveda for Men"
        WebElement ayurvedaOption = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//div[@dir='auto'][contains(.,'Massage for Men') and contains(.,'Ayurveda')]")));
        ayurvedaOption.click();

        wait.until(ExpectedConditions.urlContains("ayurveda"));
        System.out.println("✅ Ayurveda for Men page opened successfully!");

        Thread.sleep(4000);

 

        //  Find only visible service cards
        List<WebElement> services = driver.findElements(By.xpath(
        	    "//div[contains(@data-key,'skuCard') and not(.//div[contains(@aria-label,'sessions')])]"
        	));

        System.out.println("Total services visible: " + services.size());
        System.out.println("----- First 5 services -----");

     //  Loop first 5 services
        for(int i = 0; i < Math.min(5, services.size()); i++) {

            WebElement card = services.get(i);

            //  Extract Name
            String name = "";
            try {
                String aria = card.findElement(By.xpath(".//div[@aria-label]")).getAttribute("aria-label");
                name = aria.split(",")[0]; // Take first part before comma
            } catch(Exception e) {
                name = "Name not found";
            }

            //  Extract Price text
            String price = "";
            try {
                price = card.findElement(By.xpath(".//p[contains(text(),'Starts at')]")).getText();
            } catch(Exception e) {
                try {
                    price = card.findElement(By.xpath(".//p[contains(text(),'₹')]")).getText();
                } catch(Exception ex) {
                    price = "Price not found";
                }
            }

            System.out.println((i+1) + ") " + name + " --- " + price);
        }

    }

    @AfterMethod
    public void tearDown() {
        driver.quit();
    }
}


