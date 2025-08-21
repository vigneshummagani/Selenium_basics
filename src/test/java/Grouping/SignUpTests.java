package Grouping;

import org.testng.annotations.Test;

public class SignUpTests {
	
	
	@Test(priority = 1, groups = {"regression"})
	void SignupByEmail()
	{
		System.out.println("SignUp By Email");
		
	}

	@Test(priority = 2, groups = {"regression"})
	void SignupByFacebook()
	{
		System.out.println("SignUp By Facebook");
		
	}

	@Test(priority = 3, groups = {"regression"})
	void SignupByGithub()
	{
		System.out.println("SignUp By Github");
		
	}

}
