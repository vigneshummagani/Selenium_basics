package DependencyMethods;

import org.testng.Assert;
import org.testng.annotations.Test;

public class DependencyMethod {
	
	@Test(priority = 1)
	void OpenApp()
	{
		Assert.assertTrue(true);
	}
	@Test(priority = 2, dependsOnMethods = {"OpenApp"})
	void Login()
	{
		Assert.assertTrue(true);
	}
	@Test(priority = 3, dependsOnMethods = {"Login"})
	void Search()
	{
		Assert.assertTrue(false);
	}
	@Test(priority = 3, dependsOnMethods = {"Search"})
	void AdvanceSearch()
	{
		Assert.assertTrue(false);
	}
	@Test(priority = 4, dependsOnMethods = {"Login"})
	void Logout()
	{
		Assert.assertTrue(true);
	}

}
