package test_ng;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Priority_gm2 
{
	@BeforeTest
	public void setup()
	{
		System.out.println("@BeforeTest");
	}
	
	@BeforeMethod
	public void display()
	{
		System.out.println("@BeforeMethod ");
	}
	
	@Test(priority = 1 )		//giving priority for the test also can give values like 0 -1 ...
	public void xyz()
	{
		System.out.println("xyz method");
	}
	
	@Test(priority = 4, invocationCount = 3)	// same method can be executed multiple times
	public void abc()
	{
		System.out.println("abc method");
	}
	
	@Test(priority = 3)	
	public void pqr()
	{
		System.out.println("pqr method");
	}
	
	@Test(priority = 2)	
	public void efd()
	{
		System.out.println("efd method");
	}
	
	@AfterMethod
	public void aftrmthd()
	{
		System.out.println("@AfterMethod annotation");
	}
	
	@AfterTest
	public void afttst()
	{
		System.out.println("@AfterTest annotation");
	}
}
