package test_ng;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Annotation_pgm 
{
	@BeforeTest
	public void setup() {
	    System.out.println("beforetest, browser open");
	}

	@BeforeMethod
	public void mthd() {
	    System.out.println("BeforeMethod-url loading");
	}

	@Test
	public void test1() {
	    System.out.println("test1");
	}

	@Test
	public void test2() {
	    System.out.println("test2");
	}

	@Test
	public void test3() {
	    System.out.println("test3");
	}

	@Test
	public void test4() {
	    System.out.println("test4");
	}

	@AfterMethod
	public void aftmthd() {
	    System.out.println("After method");
	}

	@AfterTest
	public void teardown() {
	    System.out.println("After test");
	}

}
