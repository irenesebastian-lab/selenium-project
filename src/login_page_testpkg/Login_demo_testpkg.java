package login_page_testpkg;

import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import login_demo_pagepkg.Login_demo_pagepkg;

public class Login_demo_testpkg 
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
	public void submit()
	{
		Login_demo_pagepkg obj = new Login_demo_pagepkg(driver);
		obj.setvalues("student", "Password123");
		obj.submit();
		
		String expurl = "https://practicetestautomation.com/logged-in-successfully/";
		String acturl = obj.loginvalidation();
		
		if(expurl.equals(acturl))
		{
			System.out.println("login success");
		}
		else
		{
			System.out.println("login unsucess");
		}
	}
	
	@AfterTest
	public void destroy()
	{
		driver.quit();
	}
}
