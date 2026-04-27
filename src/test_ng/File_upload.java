package test_ng;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class File_upload 
{
	ChromeDriver driver;
	@BeforeTest
	public void start()
	{
		driver = new ChromeDriver();
		driver.get("https://demo.guru99.com/test/upload/");
		driver.manage().window().maximize();
	}
	
  @Test
  public void test()
  {
      driver.findElement(By.xpath("//*[@id=\"uploadfile_0\"]")).sendKeys("C:\\Users\\LENOVO\\Desktop\\Selenium\\screenshot");
      driver.findElement(By.xpath("//*[@id=\"terms\"]")).click();
      driver.findElement(By.xpath("//*[@id=\"submitbutton\"]")).click();
  }
	
	
}

