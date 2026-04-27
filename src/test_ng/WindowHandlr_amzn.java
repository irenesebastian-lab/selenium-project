package test_ng;

import java.io.File;
import java.time.Duration;
import java.util.ArrayList;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class WindowHandlr_amzn 
{
	ChromeDriver driver;
	@BeforeTest
	public void start() 
	{
		driver = new ChromeDriver();
		driver.get("https://www.amazon.in/ref=hsi_android_chrome_131");
		driver.manage().window().maximize();
	}
	
	@Test
	public void test() throws Exception 
	{
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		
		// String parentwindow = driver.getWindowHandle();  	// details of parent window (single window)
		
		WebElement search = driver.findElement(By.xpath("//*[@id=\"twotabsearchtextbox\"]"));
		search.sendKeys("Mobiles");
		
		WebElement iconclick = driver.findElement(By.xpath("//*[@id=\"nav-search-submit-button\"]"));
		iconclick.click();
		
		WebElement link = driver.findElement(By.xpath("/html/body/div[1]/div[1]/div[1]/div[1]/div/span[1]/div[1]/div[3]/div/div/div/div/span/div/div/div/div[2]/div/div/div[1]/a/h2"));
		link.click();
		
		File s = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);	
		FileHandler.copy(s, new File("C:\\Users\\LENOVO\\Desktop\\Selenium\\screenshot\\new.png"));	
		System.out.println("screenshot saved successfully");
		
		ArrayList<String> windows = new ArrayList <>(driver.getWindowHandles());
		driver.switchTo().window(windows.get(0));
		System.out.println(driver.getTitle());
		
		//driver.switchTo().window(parentwindow);   // switching to parent indow
	}
	@AfterTest
	public void destroy()
	{
		driver.quit();
	}
}
