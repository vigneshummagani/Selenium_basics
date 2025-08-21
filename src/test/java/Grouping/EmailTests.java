package Grouping;

import org.testng.annotations.Test;

public class EmailTests {
	
	@Test(priority = 1, groups = {"regression","functional"})
	void emailInInbox()
	{
		System.out.println("Email in InBox");
	}

	@Test(priority = 2, groups = {"regression","functional"})
	void emailInDraft()
	{
		System.out.println("Email in Draft");
	}
}
