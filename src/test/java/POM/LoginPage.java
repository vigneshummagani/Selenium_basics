package POM;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {
	
	WebDriver driver;
	
	//constructor
	LoginPage(WebDriver driver)
	{
		this.driver = driver;
	}
	//Locators
	By username = By.xpath("//input[@placeholder='Username']");
	By password= By.xpath("//input[@placeholder='Password']");
	By LoginButton = By.xpath("//button[normalize-space()='Login']");
	
	//Actions Method
	public void SetUserName(String user)
	{
		driver.findElement(username).sendKeys(user);
		
	}
	public void SetPassword(String pswd)
	{
		driver.findElement(password).sendKeys(pswd);
	}
	public void ClickLogin()
	{
		driver.findElement(LoginButton).click();
	}

}
