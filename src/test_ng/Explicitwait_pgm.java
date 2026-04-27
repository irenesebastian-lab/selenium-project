package test_ng;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Explicitwait_pgm 
{
	ChromeDriver driver;
	@BeforeTest
	public void start()
	{
		driver = new ChromeDriver();
		driver.get("https://www.ebay.com/");
		driver.manage().window().maximize();
	}
	
	@Test
	public void begin()
	{
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	    Actions act = new Actions(driver);
	    WebElement electro = driver.findElement(By.xpath("//*[@id=\"vl-flyout-nav\"]/ul/li[4]/a"));
	    act.moveToElement(electro).perform();
	    wait.until(ExpectedConditions.visibilityOfElementLocated((By.xpath("//*[@id=\"vl-flyout-nav\"]/ul/li[4]/div[2]/div[1]/nav[1]/ul/li[1]/a")))).click();
	}
}
