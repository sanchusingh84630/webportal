package zui;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class BeforeAndAfterMethod2 {
	
	//here BeforeTest will run just once before all these test cases(24-36) are being executed then the test according to priority will execute 1st & then 2nd,
	// and then the after test will execute the method for the after test will execute.
	@BeforeTest                               //it will executed only once before all the test cases are executed
	public void loginToApplication()
	{
		System.out.println("LOGIN TO APPLICATION");
	}
	@AfterTest                             //
	public void logoutFromApplication()
	{
		System.out.println("LOGOUT FROM APPLICATION");
	}
	//This method will be executed before each and every TC so 1st(BeforeTest) & then it will check if there is any before method, before method will executed before 
	//it perform the test and then it will comes to the test i.e 1st TC and then it will run AfterMethod and disconnect the DB. and then it will go to Before Method
	//again it will come to TC 2, then After Method and then finally After Test.
	
	@BeforeMethod
	public void connectFromDB()
	{
		System.out.println("DB CONNECTED");
	}
	@AfterMethod
	public void disconnectFromDB()
	{
		System.out.println("DB DISCONNECTED");
	}
	
	@Test(priority=1)       // here proirity defines which execute first other wise if not mention it will execute alphabetically order
	public void aTest1()
	{
		System.out.println("TEST CASE 1");

	}
	@Test(priority=2,description="This is logpout test")        //you can provide description to specify that particular test & it will populated in your test results.
	public void aTest2()
	{
		System.out.println("TEST CASES 2");
	}
}	

	
	
