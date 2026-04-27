package test_ng;


import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class Params_login
{
	ChromeDriver driver;
	
	@BeforeTest
	public void setup()
	{
		driver = new ChromeDriver();
		driver.get("https://keralaproperty.in/member/login/");
		driver.manage().window().maximize();
	}
	
	@Parameters({"username","password"})
	
	@Test
	public void login(String username,String password)
	{
		WebElement un = driver.findElement(By.xpath("//*[@id=\"ulogin\"]"));
		un.sendKeys(username);
		
		WebElement pass = driver.findElement(By.xpath("//*[@id=\"upass\"]"));
		pass.sendKeys(password);
	}
}
