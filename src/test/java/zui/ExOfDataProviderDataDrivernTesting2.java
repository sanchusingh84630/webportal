package zui;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class ExOfDataProviderDataDrivernTesting2 {
	
	//create a TC & in the test u need to provide the test method which need to accept the arguments
	//so once the date provides the arguments the method needs to accept these arguments as well in order to handle and work on these arguments.
	
	
    @Test(dataProvider="create")
	public void test(String username, String password)                                     // here we have to provide the arguments (below 2 variables so 2 arguments)
	{
		  WebDriverManager.chromedriver().setup();                                        // 1st Launch the browser & open the test url
		  WebDriver driver = new ChromeDriver();
    	  driver.get("https://www.saucedemo.com/");                                       // Opening the browser(copy URL and Paste here)
    	  driver.findElement(By.id("user-name")).sendKeys(username);                      // inspect username and copy id
    	  driver.findElement(By.id("password")).sendKeys(password);                       // inspect password and copy id
    	  driver.findElement(By.id("login-button")).click();                              // inspect login & copy id, and clicking on this particular button  
    	  driver.close();                                                                // Onces execution is done we close the browser
	}  
	
	@DataProvider(name = "create")                                                                  //use annotation Data Provider and then create a method
	public Object[][] dataSet()  
	{
		return new Object[][]  {                   
			{"standard_user","secret_sauce"},
			{"locked_out_user","secret_sauce"},
			{"problem_user","secret_sauce"},
			{"performance_glitch_user","secret_sauce"},
			{"error_user","secret_sauce"},
			{"visual_user","secret_sauce"},
		};

}         
}