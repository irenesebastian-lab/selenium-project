package junit_pkg;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Xpath_pgm3 
{
	ChromeDriver driver;
	
	@Before
	public void strt()
	{
		driver = new ChromeDriver();
		driver.get("https://demoqa.com/automation-practice-form");
		driver.manage().window().maximize();
	}
	
	@Test
	public void begin() throws InterruptedException
	{
		WebElement firstname = driver.findElement(By.xpath("//input[@id= \"firstName\"]"));
		firstname.sendKeys("justin");
		
		WebElement lastname= driver.findElement(By.xpath("//input[@id= \"lastName\"]"));
		lastname.sendKeys("john");
		
		WebElement email= driver.findElement(By.xpath("//input[@id= \"userEmail\"]"));
		email.sendKeys("john@gmail.com");
		
		WebElement male= driver.findElement(By.xpath(" //input[@id= \"gender-radio-1\"]"));
		male.click();
		
		WebElement mobilenumber= driver.findElement(By.xpath("//input[@id= \"userNumber\"]"));
		mobilenumber.sendKeys("9575837364");
		
		WebElement dob= driver.findElement(By.xpath("//input[@id= \"dateOfBirthInput\"]"));
		dob.sendKeys("10 Apr 2000");
		
		WebElement subject= driver.findElement(By.id("subjectsInput"));
		subject.sendKeys("physics");
		subject.sendKeys(Keys.ENTER);
		
		WebElement currentAddress= driver.findElement(By.xpath("//textarea[@id='currentAddress']" ));
		currentAddress.sendKeys("Mark road lane 3 ernakulam");
	
		WebElement submit= driver.findElement(By.xpath("//button[@id= \"submit\"]" ));
		submit.sendKeys(Keys.ENTER);

	
		Thread.sleep(6000);
	}
	
	@After
	public void end()
	{
		driver.quit();
	}
}

