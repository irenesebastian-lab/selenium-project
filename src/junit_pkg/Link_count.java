package junit_pkg;

import java.util.List;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;


public class Link_count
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
    public void number() 
    {
        List<WebElement> li = driver.findElements(By.tagName("a"));
        int count = li.size();	// to find size of list
        if(count==30)
        {
        	System.out.println("true");
        }
        else
        {
        	System.out.println(false);
        }
        System.out.println("link count is " + count);
    }
    
    @After
	public void endsession()
	{
		driver.quit();
	}
}