package PageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage extends BasePage {
  
	
	public HomePage(WebDriver driver) {
		super(driver);
		// TODO Auto-generated constructor stub
	}

	By searchInput=By.xpath("//input[@id='twotabsearchtextbox']");
	
	public void clickONserachInput() throws InterruptedException
	{
		Thread.sleep(3000);
		driver.findElement(searchInput).click();;
	}
	
}
