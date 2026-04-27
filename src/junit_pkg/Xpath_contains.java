package junit_pkg;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Xpath_contains 
{
	ChromeDriver driver;
	@Before
	public void start()
	{
		driver = new ChromeDriver();
		driver.get("https://register.rediff.com/register/register.php?FormName=user_details");
		driver.manage().window().maximize();
		
	}
	
	@Test
	public void begin() throws InterruptedException
	{
		WebElement fullname = driver.findElement(By.xpath("//input[contains(@name,'name')]"));
		fullname.sendKeys("justin");
		
		WebElement rediffmail = driver.findElement(By.xpath("//input[contains(@id,'login')]"));
		rediffmail.sendKeys("justin@gmail.com");
		
		WebElement password = driver.findElement(By.xpath("//input[contains(@id,'newpasswd')]"));
		password.sendKeys("qwerty@098");
		
		WebElement cpassword = driver.findElement(By.xpath("//input[contains(@name,'confirm_passwd')]"));
		cpassword.sendKeys("qwerty@098");
		
		WebElement recovery = driver.findElement(By.xpath("//input[contains(@name,'altemail')]"));
		recovery.sendKeys("justinj@gmail.com");
		
		WebElement mob = driver.findElement(By.xpath("//input[contains(@name,'mobno')]"));
		mob.sendKeys("9876656576");
		
		WebElement register = driver.findElement(By.xpath("//input[contains(@name,'Registerd')]"));
		register.click();
		
		Thread.sleep(3000);
	
	}
	
	
	@After
	public void endsession()
	{
		driver.quit();
	}

}