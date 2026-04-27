package test_ng;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Disable_pgm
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
	
	@Test(priority = 1)
	public void xyz()
	{
		System.out.println("xyz method");
	}
	
	@Test(priority = 2)
	public void abc()
	{
		System.out.println("abc method");
	}
	
	@Test(priority = 4,enabled = false)		// used to skip or disable priority
	public void pqr()
	{
		System.out.println("pqr method");
	}
	
	@Test(priority = 3)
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
