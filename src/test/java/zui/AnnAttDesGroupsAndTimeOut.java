package zui;

import org.testng.annotations.Test;

public class AnnAttDesGroupsAndTimeOut {

	@Test(timeOut = 200)                            //we have provided timeOUT attribute with the value 200 means that the testcase1() will be failed after 200 milliseconds.
	public void testcase1() throws InterruptedException {                            //inside the testcase1() method, we have Thread.sleep(500) which means that 
		Thread.sleep(500);                                                          // the testcase1() method will be executed after 500 milliseconds
		System.out.println("This is testcase1");
	}

	@Test
	public void testcaes2() {
		System.out.println("This is testcase2");
	}

	@Test  
	public void testcase3()  
	{  
		System.out.println("This is testcase3");  
	}
}