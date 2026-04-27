package pom_swag_page_pkg;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class Login_page 
{
	ChromeDriver driver;
  By user=By.xpath("//*[@id=\"user-name\"]");
  By pass=By.xpath("//*[@id=\"password\"]");
  By login=By.xpath("//*[@id=\"login-button\"]");
	
  public Login_page(ChromeDriver driver)
  	{
	  this.driver=driver;
  	}
  
  public void setvalues()
  	{
    driver.findElement(user).sendKeys("qwer");
    driver.findElement(pass).sendKeys("qwerty");
  	}

public void login() 
	{
    driver.findElement(login).click();
	}
}
