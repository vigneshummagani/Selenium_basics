package TestNG;

import org.testng.annotations.Test;

/*
open app
login
logout
*/ 
public class FirstTestCase {
	
	@Test(priority=1)
	void openApp() 
	{
		System.out.println("Opening Application...");
	}
	@Test(priority=2)
	void login()
	{
		System.out.println("login into application.....");
	}
	@Test(priority=3)
	void logout() 
	{
		System.out.println("logout from application.....");
	}
}
