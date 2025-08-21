package MouseActions;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class DoubleClick {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://www.w3schools.com/tags/tryit.asp?filename=tryhtml5_ev_ondblclick3");
		driver.manage().window().maximize();
		
		driver.switchTo().frame("iframeResult");
		
		WebElement Box1 = driver.findElement(By.xpath("//input[@id='field1']"));
		WebElement Box2 = driver.findElement(By.xpath("//input[@id='field2']"));
		WebElement CopyButton = driver.findElement(By.xpath("//button[normalize-space()='Copy Text']"));
		
		Thread.sleep(5000);
		
		Box1.clear();
		Box1.sendKeys("Vignesh");
		
		Actions Act = new Actions(driver);
		
		Act.doubleClick(CopyButton).perform();
		
		//Validation:box2 should contain "Vignesh"
		
		String text = Box2.getAttribute("value");
		if(text.equals("Vignesh")) {
			System.out.println("Text copied..");
		}
		else
			System.out.println("Text not copied Properly..");

	}

}
