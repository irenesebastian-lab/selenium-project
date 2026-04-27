package test_ng;

import org.testng.annotations.Parameters;
import org.testng.annotations.Test;


public class Params_pgm 
{
	@Parameters("s")
	
	@Test
	public void display(String s)
	{
		System.out.println("Value of s " + s);
	}
}
