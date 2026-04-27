package test_ng;

import java.io.File;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Work 
{
	ChromeDriver driver;
	@BeforeTest
	public void start()
	{
		driver = new ChromeDriver();
		driver.get("https://rishiherbalindia.linker.store/");
		driver.manage().window().maximize();
	}
	
	@Test(priority = 3)
	public void initiate()
	{
		 WebElement logo = driver.findElement(By.xpath("//*[@id=\"logo\"]/a/img"));
		 Boolean result = logo.isDisplayed();						 					   
		 System.out.println( result + " logo is displayed " );
		 
		 
		 List<WebElement> list = driver.findElements(By.tagName("a"));	   
	    	int count = list.size();
 		System.out.println("Total number of link is " + count);
	}
	
	@Test(priority = 2)
	public void account() throws InterruptedException 
	{
		Thread.sleep(2000);
		 WebElement myacc = driver.findElement(By.xpath("//*[@id=\"top-links\"]/ul/li[1]/a/span"));
		 myacc.click();
		  
		 WebElement register = driver.findElement(By.xpath("//*[@id=\"top-links\"]/ul/li[1]/ul/li[4]/a"));
		 register.click();
		 
		 Thread.sleep(1000);
		 WebElement cross= driver.findElement( By.xpath("//*[@id='ls-signup-overlay-v1']/div/div/div[1]/button"));
		 Actions actions = new Actions(driver);
		 actions.moveToElement(cross).click().perform();
		 
		 WebElement myac = driver.findElement(By.xpath("//*[@id=\"top-links\"]/ul/li[1]/a/span"));
		 myac.click();
		 
		 Thread.sleep(1000);
		 WebElement login = driver.findElement(By.xpath("//*[@id=\"top-links\"]/ul/li[1]/ul/li[5]/a"));
		 login.click();
		 
		 WebElement username = driver.findElement(By.xpath("//*[@id=\"cont-login-with-email\"]/form/div[1]/input"));
		 username.sendKeys("nemonas369@fengnu.com");
		 
		 WebElement password = driver.findElement(By.xpath("//*[@id=\"cont-login-with-email\"]/form/div[2]/input"));
		 password.sendKeys("Irene@2345");
		 
		 WebElement loginsubmit = driver.findElement(By.xpath("//*[@id=\"cont-login-with-email\"]/form/button[1]"));
		 loginsubmit.click();
	}
	
	@Test(priority = 1)
	public void main() throws Exception 
	{
		Thread.sleep(2000);
		WebElement skin = driver.findElement(By.xpath("//*[@id=\"menu\"]/ul/li[4]/a"));
		 skin.click();									
		 
		 	WebElement sort = driver.findElement(By.xpath("//*[@id=\"input-sort\"]"));
			Select obj = new Select(sort);				
			obj.selectByIndex(3);
			
			WebElement hover = driver.findElement(By.xpath("//*[@id=\"content\"]/div[3]/div[1]/div/div/div[1]/div/a/img"));
			Actions objj = new Actions(driver);
			objj.moveToElement(hover);
			objj.perform();
			
			WebElement addwish = driver.findElement(By.xpath("//*[@id=\"content\"]/div[3]/div[1]/div/div/div[1]/div/div[2]/div[2]/ul/li[1]/button/span"));
			addwish.click();
			
			WebElement wishlist = driver.findElement(By.xpath("//*[@id=\"top-links\"]/ul/li[2]/a"));
			wishlist.click();

			((JavascriptExecutor) driver).executeScript("window.scrollBy(0,200)");
			
			File s = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);	
			FileHandler.copy(s, new File("C:\\Users\\LENOVO\\Desktop\\Selenium\\screenshot\\herbal.png"));	
			
			Thread.sleep(2000);

	}
	@AfterTest
	public void destroy()
	{
		driver.quit();
	}
	
}


