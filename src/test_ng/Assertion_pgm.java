package test_ng;

import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Assertion_pgm
{								
	ChromeDriver driver;
	@BeforeTest
	public void begin() 
	{
		driver = new ChromeDriver();
		driver.get("https://keralaproperty.in/member/login/");
		driver.manage().window().maximize();
	}
	
	@Test
	public void titleverification()
	{
		String exptitle = "kerala";
		String acttitle = driver.getTitle();
		System.out.println("actual titile is " + acttitle);
//		if(exptitle.equalsIgnoreCase(acttitle))						
//		{
//			System.out.println("title matched");
//		}
//		else
//		{
//			System.out.println("title unmatched");
//		}
		
		
		Assert.assertEquals(exptitle, acttitle);					//hard assertion
		System.out.println("success assertion passed");			// line will only execute if assertion pass
	}
	
}