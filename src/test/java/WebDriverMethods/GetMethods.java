package WebDriverMethods;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.JavascriptExecutor;


public class GetMethods {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver(); 
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		
		
		//get (url)-open url  on the browser
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		
		//getTittle()-returns the title of the page
		System.out.println(driver.getTitle());
		
		//getCurrentUrl()-returns url of the page
		System.out.println(driver.getCurrentUrl());
		
		//getPageSource()-returns source code of the page
		System.out.println(driver.getPageSource());
		
		//getWindowHandle()-returns ID of the single Browser window
		String windowid = driver.getWindowHandle();
		System.out.println("Window ID:"+ windowid);
		
		 //getWindowHandles()-returns ID's of the Multiple Browser window
		System.out.println(driver.getWindowHandles());
		
		
		driver.findElement(By.xpath("//a[normalize-space()='OrangeHRM, Inc']")).click();
		Set<String> windowID = driver.getWindowHandles();
		System.out.println("Window ID:"+ windowID);
		
		
		
		
		

		//WebElement element = driver.findElement(By.xpath("//button[normalize-space()='30-Day Free Trial']"));

		driver.findElement(By.xpath("//button[normalize-space()='30-Day Free Trial']")).click();
		

        
        
        
		
	}

}
