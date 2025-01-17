package zui;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class DataProviderDataDrivernTesting {
	
	//create a TC & in the test u need to provide the test method which need to accept the arguments
	//so once the date provides the arguments the method needs to accept these arguments as well in order to handle and work on these arguments.
	@Test(dataProvider="dataSet")                //or u can write @Test(dataProvider="create")
	public void test(String username, String password)                          //here we have to provide the arguments (below 2 variables so 2 arguments)
	{
		System.out.println(username+"===="+password);                                  //print these 2 arguments
	}  
	
	@Test(dataProvider="create")
	public void test2(String username, String password, String test)
	{
		System.out.println(username+"===="+password+"==="+test);
	}
	
	
	
	@DataProvider                    // @DataProvider(name = "create")            //use annotation Data Provider and then create a method
	public Object[][] dataSet() 
	{
		return new Object[][]  {                   
			{"user","pass"},
			{"user1","pass1"},
			{"user2","pass2"},
			{"user3","pass3"}
		};
	}
		
	@DataProvider(name = "create")
	
	public Object[][] dataSet1() 
	{
		return new Object[][]  {                   
			{"user","pass","test"},
			{"user1","pass1","test1"},
			{"user2","pass2","test2"},
			{"user3","pass3","test3"}
		};
	

}         
}