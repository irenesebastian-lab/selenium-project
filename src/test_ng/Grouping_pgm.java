package test_ng;

import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Grouping_pgm
{
	// to create xml file right click on class name - testng - convertto testng change name(xml file is required to run through group name)
	//should run xml file if created

	@BeforeTest
	public void disply()
	{
		System.out.println("@BeforeTest");
	}
	
	@Test(groups = "smoke")
	public void method1()
	{
		System.out.println("method1");
	}
	
	@Test(groups = "sanity")
	public void method2()
	{
		System.out.println("method2");
	}
	
	@Test(groups = {"reg" ,"smoke"})
	public void method3()
	{
		System.out.println("method3");
	}
	
	@Test(groups = { "white"})
	public void method4()
	{
		System.out.println("method4");
	}
	
	@AfterTest
	public void aftrtst()
	{
		System.out.println("aftertest");
	}
	
}
