package zui;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class PassParameterLoginTestExample {
	
	public static WebDriver driver;
	
	@Parameters({"browser"})
	@Test
	public void launchWeb(String br) {
		
		if (br.equals("Firefox")) {
			WebDriverManager.firefoxdriver().setup();
			driver = new FirefoxDriver();
		} else if(br.equals("chrome")) {
			WebDriverManager.chromedriver().setup();
			driver = new ChromeDriver();
		} else if (br.equals("edge")) {
			WebDriverManager.edgedriver().setup();
			driver = new EdgeDriver();	
		}
		
		driver.get("https://www.saucedemo.com/");                                      // Opening the browser(copy URL and Paste here)
		driver.findElement(By.id("user-name")).sendKeys("standard_user");                      // inspect username and copy id
		driver.findElement(By.id("password")).sendKeys("secret_sauce");                        // inspect password and copy id
		driver.findElement(By.id("login-button")).click(); 
		driver.close();

	}

}

