package zui;

import org.testng.annotations.Test;

public class AnnAttDesDescriptionDependOnMethods {

	@Test                                   //While writing the test cases in the TestNG, you need to mention the @Test annotation before the test method.
	public void testcase1()                              //we have specified the @Test annotation before the test method, i.e., testcase1().
	{   
	   System.out.println("This is testcase1");  
	}   

	
	@Test(description="This is testcase1")                    //It is a string which is attached to the @Test annotation that describes the information about the test.
	public void testcase2()                                   //The "description" attribute provides information about the test.
	{  
	System.out.println("HR");  
	}  

	
	//DEPENDS ON METHOD:-
	@Test                     //When the 2nd test method wants to be dependent on the 1st test method, then this could be possible by the use of "dependOnMethods" attribute.
	public void WebStudentLogin()  
	{  
	System.out.println("Student login through web");  
	}  
	@Test  
	public void MobileStudentLogin()                ////MobileStudentLogin() runs before the WebStudentLogin() method as TestNG runs the test methods in an alphabetical order.
	{  
	System.out.println("Student login through mobile");  
	}  
	@Test(dependsOnMethods= {"WebStudentLogin"})                                   //  If the 1st test method fails, then the 2nd test method will not run.
	public void APIStudentLogin()  
	{  
	System.out.println("Student login through API");     
	}  
	
	// We know that the TestNG executes the test methods in alphabetical order so, in the above program, APIStudentLogin() will execute first. 
	// However, we want WebStudentLogin() method to be executed before the execution of the APIStudentLogin() method, so this would only be possible through the 
	// "dependsOnMethods" attribute. In the above program, we have specified "dependsOnMethods" attribute in an APIStudentLogin() test method and its value is 
	// "WebStudentLogin" which means that WebStudentLogin() method will be executed before the APIStudentLogin() method.
	
	@Test(dependsOnMethods= {"testcase4","testcase5"})                         // testcase1() is dependent on two methods, i.e., testcase2() and testcase3(),                                            
	 public void testcase3()                                                    //which means that these two methods will be executed before the testcase1().
	 {  
	     System.out.println("This is test case3");  
	 }  
	 @Test  
	 public void testcase4()  
	 {  
	     System.out.println("This is test case4");  
	 }  
	 @Test  
	 public void testcase5()  
	 {  
	     System.out.println("This is test case5");  
	 }  

	
}
