package test_ng;

import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Fileupload_robot_class 
{
	ChromeDriver driver;
	@BeforeTest
	public void start()
	{
		driver = new ChromeDriver();
		driver.get("https://www.ilovepdf.com/jpg_to_pdf");
		driver.manage().window().maximize();
	}
	
	@Test
	public void fileuploadpgm() throws Exception
	{
		driver.findElement(By.xpath("//*[@id=\"pickfiles\"]")).click();
		fileUpload("\"C:\\Users\\LENOVO\\Desktop\\Selenium\\screenshot\\screenshot.png\"");
	}

	private void fileUpload(String p) throws Exception
	{
		StringSelection select = new StringSelection(p);
		Toolkit.getDefaultToolkit().getSystemClipboard().setContents(select, null);
		
		Robot rob = new Robot();
		rob.delay(3000);
		
		rob.keyPress(KeyEvent.VK_CONTROL);
		rob.keyPress(KeyEvent.VK_V);
		
		rob.keyRelease(KeyEvent.VK_V);
		rob.keyRelease(KeyEvent.VK_CONTROL);
		
		rob.keyPress(KeyEvent.VK_ENTER);
		rob.keyRelease(KeyEvent.VK_ENTER);
		
		rob.delay(2000);
		System.out.println("file uploaded");
	
	}
	
	@AfterTest
	public void destroy()
	{
		driver.quit();
	}
}
