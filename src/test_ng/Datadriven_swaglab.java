package test_ng;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Datadriven_swaglab 
{
	ChromeDriver driver;
	@BeforeTest
	public void start() 
	{
		driver = new ChromeDriver();
		driver.get("https://www.saucedemo.com/");
		driver.manage().window().maximize();
	}
	
	@Test
	public void data()
	{
		 WebElement username = driver.findElement(By.xpath("//*[@id=\"user-name\"]"));
		 username.sendKeys("standard_user");
		 
		 WebElement pass = driver.findElement(By.xpath("//*[@id=\"password\"]"));
		 pass.sendKeys("secret_sauce");
		 
		 WebElement click = driver.findElement(By.xpath("//*[@id=\"login-button\"]"));
		 click.click();
		
		 
		 String expurl = "https://www.saucedemo.com/inventory.html";
		 String acturl = driver.getCurrentUrl();
		 System.out.println("actual is " + acturl);
		 
		 Assert.assertEquals(expurl, acturl);							
		System.out.println("success assertion passed");	
		 
	}
	@AfterTest
	public void destroy()
	{
		driver.quit();
	}
	
}