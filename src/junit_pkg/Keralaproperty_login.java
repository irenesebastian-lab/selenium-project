package junit_pkg;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Keralaproperty_login 
{
	ChromeDriver driver;
	@Before
	public void kp()
	{
		driver = new ChromeDriver();
		driver.get("https://keralaproperty.in/member/login/");
		driver.manage().window().maximize();
		
	}
	
	@Test
	
		public void login()
		{
			WebElement username = driver.findElement(By.id("ulogin"));
			username.sendKeys("irene@gmail.com");
			
			WebElement password = driver.findElement(By.id("upass"));
			password.sendKeys("uqwqw5");
			
			WebElement login = driver.findElement(By.id("sub_logbtn"));
			login.click();

		}
	@After
	public void end()
	{
		driver.quit();
	}
	
}
