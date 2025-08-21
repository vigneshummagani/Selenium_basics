package Selenium.Selenium.D;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public class MultipleLinksHandler {
    public static void main(String[] args) throws InterruptedException {
    	WebDriver driver = new ChromeDriver();
    	driver.get("https://testautomationpractice.blogspot.com/");
    	driver.manage().window().maximize();
    	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    	
    	String ParentWindow = driver.getWindowHandle();
    	//System.out.println(ParentWindow + driver.getTitle());
    	driver.findElement(By.xpath("//input[@id='Wikipedia1_wikipedia-search-input']")).sendKeys("selenium");
    	driver.findElement(By.xpath("//input[@type='submit']")).click();
    	
    	
    	driver.findElement(By.xpath("//a[normalize-space()='Selenium']")).click();
    	Set<String> childWindow = driver.getWindowHandles();
    	
    	for(String WindowHandle : childWindow) {
    		if(!WindowHandle.equals(ParentWindow)) {
    			driver.switchTo().window(WindowHandle);
    			//System.out.println(WindowHandle + driver.getTitle());
    			driver.switchTo().window(ParentWindow);
    			driver.findElement(By.xpath("//a[normalize-space()='Selenium in biology']")).click();
    			
    			Thread.sleep(3000);
    			driver.switchTo().window(ParentWindow);
    			driver.findElement(By.xpath("//a[normalize-space()='Selenium (software)']")).click();
    			driver.switchTo().window(ParentWindow);
    			driver.findElement(By.xpath("//a[normalize-space()='Selenium disulfide']")).click();
    		
    			System.out.println(WindowHandle + driver.getWindowHandles());
    		}
    		
    		 
    		
    	}
    	
    	 
    	
    }
}
