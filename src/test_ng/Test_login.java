package test_ng;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Test_login
{
	ChromeDriver driver;
	@BeforeTest
	public void start() 
	{
		driver = new ChromeDriver();
		driver.get("https://practicetestautomation.com/practice-test-login/");
		driver.manage().window().maximize();
	}
	
	@Test
	public void data() throws InterruptedException
	{
		 WebElement username = driver.findElement(By.xpath("//*[@id=\"username\"]"));
		 username.sendKeys("student");
		 
		 WebElement pass = driver.findElement(By.xpath("//*[@id=\"password\"]"));
		 pass.sendKeys("Password123");
		 
		 WebElement submit = driver.findElement(By.xpath("//*[@id=\"submit\"]"));
		 submit.click();
		
		 Thread.sleep(2000);
		 String expurl = "https://practicetestautomation.com/logged-in-successfully/";
		 String acturl = driver.getCurrentUrl();
		 System.out.println("actual url is " + acturl);
		 
		 Assert.assertEquals(expurl, acturl);							
		System.out.println("success url same as expected");	
		 
	}
	@AfterTest
	public void destroy()
	{
		driver.quit();
	}
	
	
}
