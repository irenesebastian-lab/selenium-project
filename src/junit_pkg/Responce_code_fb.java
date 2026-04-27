package junit_pkg;

import java.net.HttpURLConnection;
import java.net.URI;
import java.util.List;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Responce_code_fb 
{
	ChromeDriver driver;
	
	@Before
	public void start() 
	{
	driver = new ChromeDriver();
	driver.get("https://www.facebook.com");
	driver.manage().window().maximize();
	}

	
	@Test
	public void fblog()
	{
	    List<WebElement> li=driver.findElements(By.tagName("a"));
	    System.out.println("total no of links="+li.size());

	    for(WebElement a:li)
	    {
	        String link =a.getDomAttribute("href");
	        verify(link);
	    }
	}

	private void verify(String link) 
	{
		try 
		{
		    URI obj = new URI(link);
		    HttpURLConnection con = (HttpURLConnection) obj.toURL().openConnection();

		    if (con.getResponseCode() == 200) 
		    {
		        System.out.println("success response code is 200----" + link);
		    } 
		    else if (con.getResponseCode() == 404) 
		    {
		        System.out.println("Broken link response code is 404----" + link);
		    } 
		    else 
		    {
		        System.out.println("invalid link" + link);
		    }

		} 
		catch (Exception e) 
		{
		    System.out.println(e.getMessage());
		}

	}
	
	
	@After
	public void ending()
	{
		driver.quit();
	}

}