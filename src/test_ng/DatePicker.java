package test_ng;

import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import java.time.Duration;
import java.util.List;

public class DatePicker 
{
	ChromeDriver driver;
	@BeforeTest
	public void start() 
	{
		driver = new ChromeDriver();
		driver.get("https://demo.automationtesting.in/Datepicker.html");
		driver.manage().window().maximize();
	}
	@Test
	 public void datepicker() throws Exception 
	    {
	        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
	        driver.findElement(By.xpath("//*[@id=\"datepicker1\"]")).click();

	        while (true) // Find Month

	        { 	   
	        	String month = driver.findElement(By.xpath("//*[@id=\"ui-datepicker-div\"]/div/div")).getText();
	            System.out.println("month=" + month);

	            if (month.equals("August 2026")) 
	            {
	                break;
	            } 
	            
	            else 
	            {
	                // Click the 'next' icon
	                driver.findElement(By.xpath("//*[@id=\"ui-datepicker-div\"]/div/a[2]")).click();
	            }
	        }

	        // 		Method 2:	Select Date ( Iterating through list)
	        List<WebElement> date = driver.findElements(By.xpath("//*[@id=\"ui-datepicker-div\"]/table/tbody/tr/td/a"));
	        
	        for (WebElement d : date) 
	        {
	            String datetext = d.getText();
	            if (datetext.equals("23")) 
	            {
	                d.click();
	                System.out.println("Date selected");
	                break;
	            }
	        }
	    }
}



