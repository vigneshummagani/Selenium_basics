package TabAndWindows;

import java.io.IOException;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;

public class OpenInNewTab {

	public static void main(String[] args) throws IOException {
		
		ChromeOptions options = new ChromeOptions();
		options.addArguments("--disable-blink-features=AutomationControlled");
		options.setExperimentalOption("excludeSwitches", new String[]{"enable-automation"});
		options.setExperimentalOption("useAutomationExtension", false);

		WebDriver driver = new ChromeDriver(options);

		driver.get("https://demo.nopcommerce.com/");
		driver.manage().window().maximize();
		
		WebElement Register = driver.findElement(By.xpath("//a[normalize-space()='Register']"));
		
		Actions act = new Actions(driver);
		
		
		
		//control+register
		act.keyDown(Keys.CONTROL).click(Register).keyUp(Keys.CONTROL).perform();
		
		
		//switching to registration page
		List<String> ids =new ArrayList(driver.getWindowHandles());
		//ids.get(1);
		System.out.println(ids);
		
		System.out.println("If CAPTCHA appears, solve it manually and press Enter to continue...");
		System.in.read();
		
		//Registration page
		driver.switchTo().window(ids.get(1));//switch to registration page
		
		driver.findElement(By.xpath("//input[@id='FirstName']")).sendKeys("vignesh");
		
		//HomePage
		//driver.switchTo().window(ids.get(0));
		
		

	}

}