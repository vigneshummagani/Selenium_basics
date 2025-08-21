package WebDriverMethods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ConditionalMethonds {

	public static void main(String[] args) throws InterruptedException {
		
		
		 // Setup ChromeDriver (Make sure ChromeDriver is in your system PATH or managed by WebDriverManager)
        WebDriver driver = new ChromeDriver();

        // Navigate to nopCommerce
        driver.get("https://demo.nopcommerce.com/register?returnUrl=%2F");
        driver.manage().window().maximize();

      /*  // Locate search box (Example for isEnabled & isDisplayed)
        WebElement searchBox = driver.findElement(By.xpath("//input[@id='small-searchterms']"));
        System.out.println("Search box is displayed: " + searchBox.isDisplayed());
        System.out.println("Search box is enabled: " + searchBox.isEnabled());*/
        
        Thread.sleep(5000);
        
        // Locate Newsletter checkbox (Example for isSelected)
        WebElement NewsLetter = driver.findElement(By.xpath("//input[@id='Newsletter']"));
        System.out.println("Newsletter checkbox selected (before): " + NewsLetter.isSelected());

        
        // Click the checkbox to change state
        NewsLetter.click();
        System.out.println("Newsletter checkbox selected (after): " + NewsLetter.isSelected());

        // Close browser
        driver.quit();
	    

	}

}
