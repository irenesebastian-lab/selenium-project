package junit_pkg;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Test_login
{
	ChromeDriver driver;
	@Before
	public void starrt()
	{
		driver = new ChromeDriver();
		driver.get("https://practicetestautomation.com/practice-test-login/");
		driver.manage().window().maximize();
	}
	
	@Test
	public void process() throws InterruptedException
	{
		WebElement Username = driver.findElement(By.name("username"));
		Username.sendKeys("student");
		
		WebElement Password = driver.findElement(By.id("password"));
		Password.sendKeys("Password123");
		
		Thread.sleep(4000);	//java delay as millimeters
		WebElement submit = driver.findElement(By.id("submit"));
		submit.click();
	}
	
	@After
	public void endsession()
	{
		driver.quit();
	}
}