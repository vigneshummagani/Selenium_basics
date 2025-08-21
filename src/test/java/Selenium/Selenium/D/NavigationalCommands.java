package Selenium.Selenium.D;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class NavigationalCommands {

	public static void main(String[] args) throws MalformedURLException {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		//accepts url in string form only
		//driver.get("https://www.opencart.com/index.php?route=common/home");
		
		//accepts URL in the string format& URL object format
		driver.navigate().to("https://www.opencart.com/index.php?route=common/home");
		driver.navigate().to("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		
		driver.navigate().back();
		System.out.println(driver.getCurrentUrl());
		
		driver.navigate().forward();
		System.out.println(driver.getCurrentUrl());
		
		driver.navigate().refresh();
		/*
		URL myurl = new URL("https://www.opencart.com/index.php?route=common/home");
		driver.navigate().to(myurl);
		*/
		
	}

}
