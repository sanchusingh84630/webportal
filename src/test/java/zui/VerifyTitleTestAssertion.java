package zui;

import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class VerifyTitleTestAssertion{
	//we want to launch the browser & then verify the title that we are getting from ebay.com whether that matches with the expected title that we have
	// so we will create a method to verify the title
	
	@Test
	public void TitleTest()
	{                                                                     
		//the expected title is a string so we can store it into the string variable(right click and inspect anywhere in the page & search title and copy the title name
		String expectedtitle = "Electronics, Cars, Fashion, Collectibles & More | eBay";           // stored in the String Variable expected title	
		WebDriverManager.chromedriver().setup();                             // here launching chrome browser & then navigating to ebay.com
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://www.ebay.com/");
		                                                                        //Now we can use assert method to verify the expected title with the actual title
		String actualtitle = driver.getTitle();                                //this will get the title of the page i.e. ebay.com & stored in the actual title
		
		//now we have to verify whether the expected title = the actual title that is coming from the url 
		//In order to do that there is an assert class in TestNG. We don't need to create an object if this assert class , we can simply call the method 
		Assert.assertEquals(actualtitle, expectedtitle);                //we are asserting the string type so we can find string actual & expected and select that
	
	}
	
}