package Grouping;


import org.testng.annotations.Test;

public class LoginTests {
	
	//WebDriver driver;
	
	@Test (priority = 1, groups = {"sanity"})
	 void loginwithEmail()
	{
		System.out.println("login with email..");
	}
	
	@Test (priority = 2, groups = {"sanity"})
	void loginwithFacebook()
	{
		System.out.println("login with Facebook..");
	}
	
	@Test (priority = 3, groups = {"sanity"})
	void loginwithGithub()
	{
		System.out.println("login with Github..");
	}

}
