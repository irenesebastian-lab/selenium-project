package junit_pkg;

import java.util.List;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Facebook_linkaccount
{
	 ChromeDriver driver;

	    @Before
	    public void fb() 
	    {
	        driver = new ChromeDriver();
	        driver.get("https://www.facebook.com/");
	        driver.manage().window().maximize();
	    }
	    
	    @Test
	    public void begin()
	    {
	    	List<WebElement> list = driver.findElements(By.tagName("a"));	   
	    	int count = list.size();
    		System.out.println("count is " + count);

	    	
	    	if(count==33)
	    	{
	    		System.out.println("count is as expected");
	    	}
	    	else
	    	{
	    		System.out.println("count false");
	    	}
	    	
	    	for(WebElement a:list)
	    	{
	    		String link = a.getDomAttribute("href");
	    		String linkname = a.getTagName();
	    		System.out.println(link + "---" + linkname);
	    	}
	    }
	    
	    @After
	  		public void endsession()
	  		{
	  			driver.quit();
	  		}
	   
	   
}
