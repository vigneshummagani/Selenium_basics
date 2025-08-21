package Headless;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class HeadlessNopCommerceTest {
    public static void main(String[] args) {
        // Set path to chromedriver (optional if you're using WebDriverManager)
        //System.setProperty("webdriver.chrome.driver", "/path/to/chromedriver");

        // Configure ChromeOptions for headless mode
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--headless=new"); // Use new headless mode (Chrome 109+)
        options.addArguments("--window-size=1280,800"); // Set screen size

        // Launch browser
        WebDriver driver = new ChromeDriver(options);

        try {
            // Navigate to nopCommerce demo site
            driver.get("https://demo.nopcommerce.com/");

            // Verify page title
            String title = driver.getTitle();
            System.out.println("Page Title: " + title);
            if (title.equals("nopCommerce demo store")) {
                System.out.println("✅ Title verified!");
            } else {
                System.out.println("❌ Title does not match!");
            }

            // Perform a search for "Laptop"
            WebElement searchBox = driver.findElement(By.xpath("//input[@id='small-searchterms']"));
            searchBox.sendKeys("Laptop");
            driver.findElement(By.xpath("//button[normalize-space()='Search']")).click();

            // Verify search results page
            String searchResultTitle = driver.getTitle();
            System.out.println("Search Page Title: " + searchResultTitle);

        } finally {
            // Close browser
           // driver.quit();
        }
    }
}

