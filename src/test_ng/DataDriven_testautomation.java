package test_ng;

import java.io.FileInputStream;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class DataDriven_testautomation 
{
	 ChromeDriver driver;

	  @BeforeTest
	  public void setUp() 
	  {
	      driver = new ChromeDriver();
	      driver.get("https://practicetestautomation.com/practice-test-login/");
	      driver.manage().window().maximize();
	  }
	  
	  @SuppressWarnings("resource")
	@Test
	  public void test() throws Exception
	  {
		  FileInputStream f = new FileInputStream("C:\\Users\\LENOVO\\Downloads\\Book.xlsx");
		  XSSFWorkbook wb = new XSSFWorkbook(f);
		  XSSFSheet sh = wb.getSheet("sheet1");
		  int rowcount = sh.getLastRowNum();
		  System.out.println(rowcount);
		  
		  for (int i =1; i<= rowcount; i++)
		  {
			  String username = sh.getRow(i).getCell(0).getStringCellValue();
			  String password = sh.getRow(i).getCell(1).getStringCellValue();
			  
			  System.out.println("username = " + username);
			  System.out.println("password = " + password);
			  
			  driver.navigate().refresh();
			  
			  driver.findElement(By.xpath("//*[@id=\"username\"]")).sendKeys(username);
			  driver.findElement(By.xpath("//*[@id=\"password\"]")).sendKeys(password);
			  
			  driver.findElement(By.xpath("//*[@id=\"submit\"]")).click();
			  
			  String expurl = "https://practicetestautomation.com/logged-in-successfully/";
			  String acturl = driver.getCurrentUrl();
			  
			  if(expurl.equals(acturl))
			  {
				  System.out.println("login sucess");
			  }
			  else
			  {
				  System.out.println("login unsucess");
			  }
			  			 
		  }
		  
	  }
	  @AfterTest
		public void destroy()
		{
			driver.quit();
		}
}
