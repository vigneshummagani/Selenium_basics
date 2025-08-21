
package Selenium.Selenium.D;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.JavascriptExecutor;
import java.time.Duration;

public class ScrollAndClickSocialLink {

    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();

        // Step 1: Open the main website
        driver.get("https://demo.opencart.com.gr/"); // Replace with your actual URL
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().window().maximize();

        // Step 2: Click on the link that opens another website
        WebElement linkToNewSite = driver.findElement(By.xpath("//a[normalize-space()='Tablets']")); // or use By.xpath() / cssSelector
        linkToNewSite.click();

        // Wait for page to load (optional)
        Thread.sleep(3000); // Use explicit wait for production code

        // Step 3: Scroll to the bottom of the page
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollTo(0, document.body.scrollHeight);");

        // Optional: Wait to ensure everything at bottom loads
        Thread.sleep(2000);

        // Step 4: Click the social media link (e.g., Facebook)
        WebElement socialLink = driver.findElement(By.xpath("//a[normalize-space()='About Us']"));
        js.executeScript("arguments[0].scrollIntoView(true);", socialLink);
        socialLink.click();


        // Done!
    }
}



