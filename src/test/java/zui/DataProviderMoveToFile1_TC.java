package zui;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class DataProviderMoveToFile1_TC {
	
	//create a TC & in the test u need to provide the test method which need to accept the arguments
	//so once the date provides the arguments the method needs to accept these arguments as well in order to handle and work on these arguments.
	

	@Test(dataProvider="dataSet",dataProviderClass=DataProviderMoveToFile2_Data.class)     
	public void test(String username, String password)                          //here we have to provide the arguments (below 2 variables so 2 arguments)
	{
		System.out.println(username+"===="+password);                                  //print these 2 arguments
	}  
	
	@Test(dataProvider="create",dataProviderClass=DataProviderMoveToFile2_Data.class)
	public void test2(String username, String password, String test)
	{
		System.out.println(username+"===="+password+"==="+test);
	}
	
	
	
	
}         
