package TestNGAssertions;


import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
public class LoginAssert {
	

	@Test
	public void loginTest() {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		
		driver.findElement(By.name("username")).sendKeys("Admin");
		driver.findElement(By.name("password")).sendKeys("admin123");
		driver.findElement(By.xpath("//button[@type='submit']")).click();

	  

	    // Assert the home page URL or welcome message
	    String expectedURL = "https://opensource-demo.orangehrmlive.com/web/index.php/dashboard/index";
	    Assert.assertEquals(driver.getCurrentUrl(), expectedURL, "Login failed or wrong redirect");
	}


}
