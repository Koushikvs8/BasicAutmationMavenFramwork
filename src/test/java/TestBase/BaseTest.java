package TestBase;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import PageObjects.HomePage;

public class BaseTest {
   
	public static WebDriver driver ;
	
	@BeforeMethod
	public void setup() throws InterruptedException
	{
		driver= new ChromeDriver();
		driver.get("https://www.amazon.in/");
		Thread.sleep(3000);
	}

	

	@AfterMethod
	public void tearDown()
	{
		driver.close();
	}
}
