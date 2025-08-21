package POM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class PageFactoryLoginPage2 {
	
	WebDriver driver;
	
	PageFactoryLoginPage2(WebDriver driver)
	{
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	//Loactors
	@FindBy(xpath= "//input[@placeholder='Username']") WebElement username;
	@FindBy(xpath= "//input[@placeholder='Password']") WebElement password;
	@FindBy(xpath= "//input[@placeholder='Password']") WebElement Loginbutton;
	
	//Actions Method
		public void SetUserName(String user)
		{
			username.sendKeys(user);
			
		}
		public void SetPassword(String pswd)
		{
			password.sendKeys(pswd);
		}
		public void ClickLogin()
		{
			Loginbutton.click();
		}

	

	
}
