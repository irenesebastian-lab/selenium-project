package junit_pkg;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Xpath_pgm1
{
	ChromeDriver driver;
	
	@Before
	public void xpath()
	{
		driver = new ChromeDriver();
		driver.get("https://practicetestautomation.com/practice-test-login/");
		driver.manage().window().maximize();	
	}
	
	@Test
	public void process() throws InterruptedException
	{
		WebElement username = driver.findElement(By.xpath("//input[@id=\"username\"]"));
		username.sendKeys("irene");
		
		WebElement passwod = driver.findElement(By.xpath("//input[@id=\"password\"]"));
		passwod.sendKeys("qwerty");
		
		Thread.sleep(4000);
		
		WebElement submit = driver.findElement(By.xpath("//button[@id=\"submit\"]"));
		submit.click();
	}
	
	@After
	public void end()
	{
		driver.quit();
	}

}
