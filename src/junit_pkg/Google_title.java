package junit_pkg;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.chrome.ChromeDriver;

public class Google_title
{
	ChromeDriver driver ;
	@Before
	public void setup()
	{
	driver = new ChromeDriver();
	driver.get("https://www.google.com/");
	driver.manage().window().maximize();
	}
	
	
	@Test
	public void titleverification()
	{
	String actltitle = driver.getTitle();
	String expcttitle = "google";
	
	if(actltitle .equalsIgnoreCase(expcttitle))
	{
		System.out.println("title matched");
		
	}
	else
	{
		System.out.println("title unatched");
	}
	
	}
	
	@After
	public void endsession()
	{
	driver.quit();
	}
	
}
