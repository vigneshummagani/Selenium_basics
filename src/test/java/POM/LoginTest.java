package POM;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import junit.framework.Assert;

public class LoginTest {
	
	WebDriver driver;

	@BeforeClass
	void SetUp()
	{
		driver = new ChromeDriver();
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	}
	@Test
	void TestLogin()
	{
		PageFactoryLoginPage2 lp = new PageFactoryLoginPage2(driver);
		lp.SetUserName("Admin");
		lp.SetPassword("admin123");
		lp.ClickLogin();
		
		Assert.assertEquals(driver.getTitle(), "OrangeHRM");
	}
	@AfterClass
	void TearDown()
	{
		driver.quit();
	}
}
