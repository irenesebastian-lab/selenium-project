package test_ng;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

//without prioritizing it prints alphabetically with test method names

public class priority_pgm 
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
	
	@Test
	public void xyz()
	{
		System.out.println("xyz method");
	}
	
	@Test
	public void abc()
	{
		System.out.println("abc method");
	}
	
	@Test
	public void pqr()
	{
		System.out.println("pqr method");
	}
	
	@Test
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

