package junit_pkg;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Amazon 
{
	ChromeDriver driver;
	
	@Before
	public void start()
	{
		driver = new ChromeDriver();
		driver.get("https://www.amazon.in/");
		driver.manage().window().maximize();
	}
	
	@Test
	public void run() throws InterruptedException
	{
		WebElement sell = driver.findElement(By.xpath("//div[@id=\"nav-xshop\"]/ul/li[3]/div/a"));
		sell.click();
		Thread.sleep(10000);

		WebElement mobiles = driver.findElement(By.xpath("//div[@id=\"nav-xshop\"]/ul/li[5]/div/a"));
		mobiles.click();
		Thread.sleep(5000);

		WebElement search = driver.findElement(By.id("twotabsearchtextbox"));
		search.sendKeys("mobiles");
		search.sendKeys(Keys.ENTER);
		Thread.sleep(5000);
	}
	
	@After
	public void end()
	{
		driver.quit();
	}
}

