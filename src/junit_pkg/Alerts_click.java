package junit_pkg;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;


public class Alerts_click 
{
	ChromeDriver driver;
	
	@Before
	public void  alerts()
	{
		driver = new ChromeDriver();
		driver.get("https://demo.automationtesting.in/Alerts.html");
		driver.manage().window().maximize();
	}
	
	@Test
	public void alertmethod() throws InterruptedException
	{
		WebElement click1 = driver.findElement(By.xpath("//*[@id=\"OKTab\"]/button"));
		click1.click();
		Alert alert1 = driver.switchTo().alert();
		String value = alert1.getText();
		 System.out.println("alert1 text = " + value);

		    Thread.sleep(2000);
		    alert1.accept(); 
		    
		    
		    WebElement click2 = driver.findElement(By.xpath("/html/body/div[1]/div/div/div/div[1]/ul/li[2]/a"));
			click2.click();
			
			WebElement click3 = driver.findElement(By.xpath("//*[@id=\"CancelTab\"]/button"));
			click3.click();
			
			Alert alert2 = driver.switchTo().alert();
			String value2 = alert2.getText();
			 System.out.println("alert2 text = " + value2);
			 Thread.sleep(2000);
			    alert2.accept(); 
			 
		    WebElement click4 = driver.findElement(By.xpath("/html/body/div[1]/div/div/div/div[1]/ul/li[3]/a"));
				click4.click();
				
			WebElement click5 = driver.findElement(By.xpath("//*[@id=\"Textbox\"]/button"));
			click5.click();
				
				Alert alert3 = driver.switchTo().alert();
				String value3 = alert3.getText();
				 System.out.println("alert3 text = " + value3);
				 alert3.sendKeys("jacob");
				 Thread.sleep(2000);
				    alert3.accept(); 
				    
					 Thread.sleep(2000);

	}
	
	@After
	public void ending()
	{
		driver.quit();
	}
}
