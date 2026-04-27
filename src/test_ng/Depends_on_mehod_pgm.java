package test_ng;

import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Depends_on_mehod_pgm 
{
	@BeforeTest
	public void start()
	{
		System.out.println("@Before Test");
	}
	
	@Test(priority = 2)
	public void register()
	{
		System.out.println("Register method");
	}
	
	@Test(priority = 1,dependsOnMethods = "register")		//login method is depended on register()
	public void login()										//only if register method successfully runs, content on login works
	{
		System.out.println("Login method");
	}
	
	@Test(priority = 3,dependsOnMethods = {"register","login"})		// homepage depends register and login so hence to run properly content on login ad register should work before
	public void homepage()
	{
		System.out.println("Homepage method");
	}
	
	@AfterTest
	public void aftrtst()
	{
		System.out.println("@After Test");
	}
	
}
