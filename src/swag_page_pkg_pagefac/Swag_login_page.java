package swag_page_pkg_pagefac;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Swag_login_page 
{
	ChromeDriver driver;
	
	// Locating web element using page factory
	
	@FindBy(xpath = "//*[@id=\"user-name\"]") WebElement username;
	
	@FindBy(xpath = "//*[@id=\"password\"]") WebElement password;
	
	@FindBy(xpath = "//*[@id=\"login-button\"]") WebElement loginbtn;
	
	
	public void setvalues()			//for passing input values for text fields
	{
		// by page factory we can replace driver.findelement(Byxpath"ssdsd");
		username.sendKeys("ire");
		password.sendKeys("234");
	}
	
	public void login()				
	{
		loginbtn.click();
	}
	
	public Swag_login_page (ChromeDriver driver)		// its a constructor
	{
		this.driver = driver;
		PageFactory.initElements(driver, this);			//used to initialize the web element by creating constructor
	}

}
