package junit_pkg;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.chrome.ChromeDriver;

public class Facebook_login 
{
	ChromeDriver driver;
	@Before
	public void fb()
	{
		driver = new ChromeDriver();
		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();
		
	}
	
	@Test
	public void title()
	{
		String act = driver.getTitle();
		System.out.println("value is " + act);
	}
	
	@After
	public void end()
	{
		driver.close();
	}
}
