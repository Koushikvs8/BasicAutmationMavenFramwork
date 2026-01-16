package Tests;

import org.testng.annotations.Test;

import PageObjects.BasePage;
import PageObjects.HomePage;
import TestBase.BaseTest;

public class Homepagetests extends BaseTest {
	HomePage Homepage;
	@Test
	public void ValidateHomepage() throws InterruptedException
	{
		Homepage=new HomePage(driver);
		Thread.sleep(3000);
		Homepage.clickONserachInput();
	}
}
