package zui;

import org.testng.annotations.Test;

@Test(groups="user-registration")
public class GroupTestCases {
	
	
	@Test(priority=1,groups="regression")                                             //use different methods for test cases
	public void aTest1()
	
	{
		System.out.println("TEST CASE 1");

	}
	
	@Test(priority=2,groups="regression")        
	public void bTest2()
	{
		System.out.println("TEST CASES 2");
	}
	
	@Test(groups= {"regression", "bvt"})
	public void cTest3()
	{
		System.out.println("TEST CASES 3"); 
	}
	
	@Test(groups="byt")
	public void dTest4()
	{
		System.out.println("TEST CASES 4");
	}
	
}	

	
	
