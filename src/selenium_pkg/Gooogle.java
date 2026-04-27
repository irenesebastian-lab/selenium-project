package selenium_pkg;

import org.openqa.selenium.chrome.ChromeDriver;

public class Gooogle
{

	public static void main(String[] args) 
	{
		// ChromeDriver
		//EdgeDriver
		//FirefoxDriver
		
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://www.google.com/");	//get used to open the selected url
		driver.manage().window().maximize();	//to maximize the window
		
		//driver.close(); 	//used to close single tab in browser
		  driver.quit();		//to close the browser
	}

}
