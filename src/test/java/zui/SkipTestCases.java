package zui;

import org.testng.SkipException;
import org.testng.annotations.Test;

public class SkipTestCases {
	
	Boolean datasetup = true;                                     //condition define for 3rd test case
	
	@Test(enabled=false)                                           // here use the annotation(Test) and utilize the attribute
	public void SkipTest1()                          //this is the method or TCs that you want to implement
	{
		System.out.println("Skipping this test as it is not complete");
	}
	
	@Test
	public void SkipTest2()                         
	{
		System.out.println("Skipping this test forcefully");
		throw new SkipException("Skipping this test");                      
	}
		
	@Test	
	public void SkipTest3()                          
	{
		System.out.println("Skipping this test based on condition");
		if(datasetup==true)                                                    //if the condition is true it will print 2 and 3 test cases
		{
			System.out.println("Execute the test");
		}
		else                                                                 // if it is false it comes to else and skip both of these test cases or all the TCs.
		{
			System.out.println("DO not execute further steps");                                          
			throw new SkipException("Do not execute further steps");
		}
		
	}
}


