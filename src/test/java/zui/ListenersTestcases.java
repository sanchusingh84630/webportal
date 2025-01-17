package zui;

import org.testng.Assert;
import org.testng.annotations.Test;

public class ListenersTestcases {
	
	public class Testcases   
	{  
	@Test  
	public void testtopass()  
	{  
	Assert.assertTrue(true);                  // Assert.assert true is a method that verifies a boolean condition and ensures it evaluates to true
	}  
	@Test  
	public void testtofail()   
	{  
	Assert.assertFalse(false);              // If the boolean value is false, then assertion passes the test case, and if the boolean value is true, 
	}   									// then assertion aborts the test case by an exception.
	}  
	

}
