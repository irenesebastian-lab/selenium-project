package swag_test_pkg_pagefac;

import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import swag_page_pkg_pagefac.Swag_login_page;

public class Swag_login_test 
{

	ChromeDriver driver;
	@BeforeTest
	public void start() 
	{
		driver = new ChromeDriver();
		driver.get("https://www.saucedemo.com/");
		driver.manage().window().maximize();
	}
	
	@Test
	public void login()
	{
		Swag_login_page obj = new Swag_login_page(driver);
		obj.setvalues();
		obj.login();
	}
}
