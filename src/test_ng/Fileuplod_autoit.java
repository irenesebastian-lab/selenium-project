package test_ng;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Fileuplod_autoit
{
	ChromeDriver driver;
	@BeforeTest
	public void start()
	{
		driver = new ChromeDriver();
		driver.get("https://www.ilovepdf.com/jpg_to_pdf");
		driver.manage().window().maximize();
	}
	
	@SuppressWarnings("deprecation")
	@Test
	public void fileuploadpgm() throws Exception
	{
		driver.findElement(By.xpath("//*[@id=\"pickfiles\"]")).click();
		Thread.sleep(3000);

		 Runtime.getRuntime().exec("C:\\Users\\LENOVO\\Desktop\\Selenium\\Autoit\\fileupload.exe");
		 Thread.sleep(2000);
	}
	
	
}