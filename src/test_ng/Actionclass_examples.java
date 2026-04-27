package test_ng;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Actionclass_examples 
{
	ChromeDriver driver;
	@BeforeTest
	public void start()
	{
		driver = new ChromeDriver();
		driver.get("https://webdriveruniversity.com/Actions/index.html");
		driver.manage().window().maximize();
	}
	
	@Test(priority = 1)
	public void drdp()
	{
		WebElement abc = driver.findElement(By.xpath("//*[@id=\"draggable\"]/p/b"));
		WebElement def = driver.findElement(By.xpath("//*[@id=\"droppable\"]"));

		Actions obj = new Actions(driver);
		obj.dragAndDrop(abc, def);
		obj.perform();
	}
	
	@Test(priority = 2)
	public void doublec()
	{
		WebElement ghi = driver.findElement(By.xpath("//*[@id=\"double-click\"]/h2"));
		
		Actions obj = new Actions(driver);
		obj.doubleClick(ghi);
		obj.perform();
	}
	
	@Test(priority =3)
	public void hover()
	{
		WebElement hover = driver.findElement(By.xpath("//*[@id=\"div-hover\"]/div[1]/button"));
		
		Actions obj = new Actions(driver);
		obj.moveToElement(hover);
		obj.perform();

	}
	
	@Test(priority =4)
	public void rightclick()
	{
		WebElement clicx = driver.findElement(By.xpath("//*[@id=\"div-hover\"]/div[2]/button"));
		
		Actions obj = new Actions(driver);
		obj.contextClick(clicx);
		obj.perform();

	}
	
	@Test(priority =5)
	public void clickhold()
	{
		WebElement clickhold = driver.findElement(By.xpath("//*[@id=\"click-box\"]/p"));
		
		Actions obj = new Actions(driver);
		obj.clickAndHold(clickhold);
		obj.perform();

	}
}
