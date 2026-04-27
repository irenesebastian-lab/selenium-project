package login_demo_pagepkg;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Login_demo_pagepkg 
{

	ChromeDriver driver;
	
	// Locating web element using page factory
	
	@FindBy(xpath = "//*[@id=\"username\"]") WebElement username;
	
	@FindBy(xpath = "//*[@id=\"password\"]") WebElement password;
	
	@FindBy(xpath = "//*[@id=\"submit\"]") WebElement submitbtn;
	
	
	public void setvalues (String un , String pass)			//for passing input values for text fields
	{
		username.sendKeys(un);
		password.sendKeys(pass);
	}
	
	public void submit() 
	{
		submitbtn.click();
	}
	
	public String loginvalidation()
	{
		return driver.getCurrentUrl();
		
	}
	
	public Login_demo_pagepkg (ChromeDriver driver)		// its a constructor
	{
		this.driver = driver;
		PageFactory.initElements(driver, this);			//used to initialize the web element by creating constructor
	}

}
