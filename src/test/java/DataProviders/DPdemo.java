package DataProviders;

import java.time.Duration;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import junit.framework.Assert;


public class DPdemo {
	
	WebDriver driver;
	//WebElement Username;
	@BeforeClass
	void OpenApp()
	{
		driver = new ChromeDriver();
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	}
	@Test(dataProvider = "dp")
	void Login(String username,String pwd) throws InterruptedException
	{
		WebElement ID = driver.findElement(By.xpath("//input[@placeholder='Username']"));
		ID.sendKeys(username);
		
		
		WebElement password = driver.findElement(By.xpath("//input[@placeholder='Password']"));
		password.sendKeys(pwd);
		
		driver.findElement(By.xpath("//button[normalize-space()='Login']")).click();
		
		//driver.switchTo().alert().dismiss();
		
		//Thread.sleep(3000);
		
		
	    boolean logo = driver.findElement(By.xpath("//i[@class='oxd-icon bi-stopwatch']")).isDisplayed();
		
		System.out.println(logo);
		
		
		if(logo == true) 
		{
			
		driver.findElement(By.xpath("//p[@class='oxd-userdropdown-name']")).click();
		driver.findElement(By.xpath("//a[normalize-space()='Logout']")).click();
		
		Assert.assertTrue(true);
		}
		else
		{
			Assert.fail();
		}
		ID.clear();
		password.clear();
		
	}
	
	
	@AfterClass
	void teardown() 
	{
		driver.quit();
	}
	
	@DataProvider(name ="dp",indices = {0,2,3})
	Object[][] Logindata()
	{
		Object data[][] = {
				{"Admin","admin123"},
			    {"locked_out_user","secret_sauce"},
				{"problem_user","secret_sauce"},
				{"Admin","admin123"},
				{"error_user", "secret_sauce"},
				{"visual_user","secret_saucee"}
				
		                  };
		return data;
	}
	
	
}
