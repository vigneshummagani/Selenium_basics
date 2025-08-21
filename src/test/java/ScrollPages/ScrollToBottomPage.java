package ScrollPages;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ScrollToBottomPage {
	public static void main(String[]args) throws InterruptedException {
		 WebDriver driver = new ChromeDriver();
		 
		 driver.get("https://demo.nopcommerce.com/");
		driver.manage().window().maximize();
		
		JavascriptExecutor js = (JavascriptExecutor) driver;
		
		Thread.sleep(5000);
		js.executeScript("window.scrollTo(0, document.body.scrollHeight);");
	}

}
