package junit_pkg;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Logo_is_displayed 
{		  ChromeDriver driver;

	 @Before
	    public void rediff() 
	    {
	        driver = new ChromeDriver();
	        driver.get("https://register.rediff.com/register/register.php?FormName=user_details");
	        driver.manage().window().maximize();
	    }
	 
	 @Test
	 public void display()
	 {
		 WebElement logo = driver.findElement(By.xpath("//div[@class=\"logo\"]/a/img"));
		 Boolean result = logo.isDisplayed();						 					   //isDisplayed used to check whether logo is displayed
		 System.out.println( result + " logo is displayed " );
		 
		 
		 WebElement radiofemale = driver.findElement(By.xpath("/html/body/div[2]/div[2]/form/div/div[9]/div/label[2]/input"));
		 radiofemale.click();
		 Boolean result2 = radiofemale.isSelected();										//isSelected used to ensure radio button is selected
		 if(result2 == true)
		 {
			 System.out.println("radio is selected");
		 }
		 else
		 {
			 System.out.println("not selected");
		 }
		 
		 WebElement check = driver.findElement(By.xpath("/html/body/div[2]/div[2]/form/div/div[15]/div/input"));
		 check.click();
		 Boolean result3 = check.isSelected();												//isSelected used to ensure radio button is selected
		 
		 if(result3 == true)
		 {
			 System.out.println("checkbox is selected");
		 }
		 else
		 {
			 System.out.println("check box not selected");
		 }
		 
		 WebElement createaccnt = driver.findElement(By.xpath("//*[@id=\"Register\"]"));
		 Boolean result4 = createaccnt.isEnabled();											//isEnabled used to ensure create button is enabled
		
		 if(result4==true)
		 {
			 System.out.println("submit button enabled");
		 }
		 else
		 {
			 System.out.println("submit button disabled");
		 }
		 
	 }
	
	 @After
		public void endsession()
		{
			driver.quit();
		}
}


// validation methods  -> isDisplayed, isEnabled, isSelected