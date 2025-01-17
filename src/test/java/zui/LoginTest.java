package zui;

import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class LoginTest {
	
	
	@Test(priority=2)       // here proirity defines which execute first other wise if not mention it will execute alphabetically order
	public void aTest1()
	
	{
		System.out.println("TEST CASE 1");

	}
	
	@Test(priority=1,description="This is logpout test")        //you can provide description to specify that particular test & it will populated in your test results.
	public void aTest2()
	{
		System.out.println("TEST CASES 2");
	}
}	

	
	
