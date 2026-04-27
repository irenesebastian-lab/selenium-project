package junit_pkg;

import java.util.List;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class rediff_linkcount 
{
	  ChromeDriver driver;

	    @Before
	    public void rediff() 
	    {
	        driver = new ChromeDriver();
	        driver.get("https://register.rediff.com/register/register.php?FormName=user_details");
	        driver.manage().window().maximize();
	    }
	    
	    @Test
	    public void number() throws InterruptedException 
	    {
	        List<WebElement> li = driver.findElements(By.tagName("a"));
	        int count = li.size(); 
	       
	        if(count == 5)
	        {
	        	System.out.println("true");
	        }
	        else
	        {
	        	System.out.println("false");
	        }
	        System.out.println("link count is " + count);

	        for(WebElement e:li )
	        {
	        	String link = e.getDomAttribute("href");
	        	String linktext = e.getTagName();
	        	System.out.println(link+"---------"+linktext);
	        }
	        
	        Thread.sleep(2000);
	    }
	        
	    @After
		public void endsession()
		{
			driver.quit();
		}
}
