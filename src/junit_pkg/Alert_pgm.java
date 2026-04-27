package junit_pkg;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Alert_pgm 
{
	ChromeDriver driver;
	
	@Before
	public void drop()
	{
		        driver = new ChromeDriver();
		        driver.get("file:///D:/Notepad++/alert.html");
		        driver.manage().window().maximize();
    }
	
	@Test
	public void begin() throws InterruptedException
	{
		
		WebElement alertbox = driver.findElement(By.xpath("/html/body/input[1]"));
		alertbox.click();
	    Alert alrt = driver.switchTo().alert(); //Switch to alert box
	    String text = alrt.getText();
	    System.out.println("alert text=" + text);

	    Thread.sleep(2000);
	    alrt.accept(); 
	    
	    
		
		
		WebElement firstname = driver.findElement(By.xpath("/html/body/input[2]"));
		firstname.sendKeys("jacob");
		
		WebElement lastname = driver.findElement(By.xpath("/html/body/input[3]"));
		lastname.sendKeys("alan");
		
		
	}
	
	
}
