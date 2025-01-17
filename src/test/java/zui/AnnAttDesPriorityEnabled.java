package zui;

import org.testng.annotations.Test;

public class AnnAttDesPriorityEnabled {
	
	public class Fruits  
	{  
	@Test  
	public void mango()                                           // the default priority of mango() test method is 0, so it will be executed first.
	{  
	System.out.println("I am Mango");  
	}  
	
	@Test(priority=2)  
	public void apple()                                          //The apple() test method has the highest priority, so it will be executed last.
	{  
	System.out.println("I am Apple");  
	}  
	
	@Test(priority=1)  
	public void watermelon()                                    //The watermelon() test method will run after mango() method 
	{  
	System.out.println("I am Watermelon");  
	}  

	}
	
	@Test  
	public void c_language()  
	{  
	System.out.println("C language");  
	}  
	@Test(enabled=false)  
	public void jira()                                      //the value of the enabled attribute in jira() test method is false, so this method will not be invoked.
	{  
	System.out.println("JIRA is a testing tool");  
	}  
	@Test  
	public void java()  
	{  
	System.out.println("JAVA language");  
	}  
	}