package test_ng;

import java.io.File;
import java.io.IOException;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class Screenshot_pgm 
{
	ChromeDriver driver;
	@Before 
	public void screen()
	{
		driver = new ChromeDriver();
		driver.get("https://register.rediff.com/register/register.php?FormName=user_details");
		driver.manage().window().maximize();
	}
	
	@Test
	public void screenshotmethod() throws IOException
	{
		File s = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);	// casting the driver object to the take screenshot  interface to take screenshot screenshot
		
		FileHandler.copy(s, new File("C:\\Users\\LENOVO\\Desktop\\Selenium\\screenshot\\screenshot.png"));		//file handler is used to copy or save files
		
		System.out.println("screenshot saved successfully");
		
		
		WebElement button = driver.findElement(By.xpath("/html/body/div[1]/div/div[1]/a/img"));
		File s1 = button.getScreenshotAs(OutputType.FILE);
		FileHandler.copy(s1, new File("./Screenshot/logoshot.png"));
	}
	
	@After
	public void ending()
	{
		driver.quit();
	}
	
}