package junit_pkg;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Xpth_pgm2 
{
	ChromeDriver driver;
	@Before
	public void start()
	{
		driver = new ChromeDriver();
		driver.get("https://keralaproperty.in/member/login/");
		driver.manage().window().maximize();
		
	}
	
	@Test
	public void login() throws InterruptedException
	{
		WebElement username = driver.findElement(By.xpath("//input[@id=\"ulogin\"]"));
		username.sendKeys("jacob");
		
		WebElement password = driver.findElement(By.xpath("//input[@id=\"upass\"]"));
		password.sendKeys("qwerty");
		
		Thread.sleep(3000);
		
		WebElement login = driver.findElement(By.xpath("//input[@id=\"sub_logbtn\"]"));
		login.click();
	}
	
	@After
	public void end()
	{
		driver.quit();
		
	}
}
