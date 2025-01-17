package zui;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import io.github.bonigarcia.wdm.WebDriverManager;

public class VerifyTitleAndTextTestHardSoftAssert{
	//we want to launch the browser & then verify the title that we are getting from ebay.com whether that matches with the expected title that we have
	// so we will create a method to verify the title
	
	@Test
	public void TitleTest()
	{            
		//use soft assert instead of hard assert - simply create object of the class 
		SoftAssert softassert = new SoftAssert();      
		//the expected title is a string so we can store it into the string variable(right click and inspect anywhere in the page & search title and copy the title name
		String expectedtitle = "Electronics, fail Cars, Fashion, Collectibles & More | eBay";           // stored in the String Variable expected title	
		String expectedtext = "Search";                                                             // another variable need to check
		WebDriverManager.chromedriver().setup();                             // here launching chrome browser & then navigating to ebay.com
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://www.ebay.com/");
		                                                                        //Now we can use assert method to verify the expected title with the actual title
		String actualtitle = driver.getTitle();                                //this will get the title of the page i.e. ebay.com & stored in the actual title
		System.out.println("Verifying title");
		
		//now we have to verify whether the expected title = the actual title that is coming from the url 
		//In order to do that there is an assert class in TestNG. We don't need to create an object if this assert class , we can simply call the method 
		softassert.assertEquals(actualtitle, expectedtitle, "Title verification Fail");      //we are asserting the string type so we can find string actual & expected and select that
		
		//here 2nd actual is something which we need to get from the particular page how ?- we can simple store it in the actualtext variable, copy the xpath for search element
		// that we get from inspect and paste the xpath and then getAttribute by the attribute name of search i.e., value(is the attribute).
		String actualtext = driver.findElement(By.xpath("//*[@id=\"gh-btn\"]")).getDomAttribute("value");   //here it will get the value for that particular attribute and 
		System.out.println("Verifying Text");																									// store it in the actual text
				//getAttribute("value"); 
		softassert.assertEquals(actualtext, expectedtext, "Text verification Fail");       // here we have to verify also if u want u can put your custom message
		System.out.println("Closing browser");
		driver.close();
		softassert.assertAll();                 // add this to report any failure or any assertion failure in this particular test case. without this it will not report and test pass
		                                       // assertAll() method is used to throw an exception and report all failures that occur during a test.
	}
	
}