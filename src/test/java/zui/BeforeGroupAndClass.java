package zui;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterGroups;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeGroups;
import org.testng.annotations.Test;

@Test(groups="user-registration")
public class BeforeGroupAndClass {
	
	@BeforeClass                                       // This method will always run before all the test cases i.e., Prior to that 
	public void beforeclass()
	
	{
		System.out.println("Run this before class");

	}
	
	@AfterClass                                       // This method will run after (before class and all the test cases present in the current class )
	public void afterclass()
	
	{
		System.out.println("Run this after class");

	}
	
	@BeforeGroups(value="regression")                          // Suppose i want to execute this method always whenever i am trying to run the regression test cases
	public void beforeGroup()
	
	{
		System.out.println("Run this method before regression");

	}
	
	@AfterGroups(value="regression")                                      // this will run after  the TCs in regression test suits of before groups
	public void afterGroup()
	
	{
		System.out.println("Run this method after regression");

	}
	
	
	@Test(priority=1,groups="regression")                                             //use different methods for test cases like regression, bvt,...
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

	
	
