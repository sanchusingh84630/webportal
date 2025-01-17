package zui;

import org.testng.annotations.DataProvider;

public class DataProviderMoveToFile2_Data {
	
	@DataProvider                      //use annotation Data Provider and then create a method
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

