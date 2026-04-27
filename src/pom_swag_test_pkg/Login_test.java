package pom_swag_test_pkg;

import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import pom_swag_page_pkg.Login_page;

public class Login_test 
{
  ChromeDriver driver;

  @BeforeTest
  public void setUp() 
  {
      driver = new ChromeDriver();
      driver.get("https://www.saucedemo.com/");
      driver.manage().window().maximize();
  }

  @Test
  public void testlogin()
  {
	  Login_page ob = new  Login_page(driver); //calling constructor of login_page, here driver contains the browser details driver = new ChromeDriver();
      ob.setvalues();
      ob.login();
  }
}

