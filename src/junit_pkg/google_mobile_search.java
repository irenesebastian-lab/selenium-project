package junit_pkg;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class google_mobile_search 
{
ChromeDriver driver;
	
	@Before
	public void start()
	{
		driver = new ChromeDriver();
		driver.get("https://www.google.com/");
		driver.manage().window().maximize();
	}
	
	@Test
	public void begin() throws InterruptedException
	{
		WebElement search = driver.findElement(By.xpath("//textarea[@id='APjFqb']"));
		search.sendKeys("mobiles");
		
		WebElement searchh = driver.findElement(By.xpath("//input[@value=\"Google Search\"]"));
		searchh.click();

		
		Thread.sleep(4000);
	}
	
	
	@After
	public void end()
	{
		driver.quit();
	}
}
