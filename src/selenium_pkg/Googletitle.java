package selenium_pkg;

import org.openqa.selenium.chrome.ChromeDriver;

public class Googletitle 
{

	public static void main(String[] args)
	{
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://www.google.com/");	
		driver.manage().window().maximize();
		
		String actltitle = driver.getTitle();
		String exptitle = "google";
		
		if(actltitle.equalsIgnoreCase (exptitle))
		{
			System.out.println("Title matched");
		}
		else
		{
			System.out.println("Title unmatched");
		}
		
		driver.quit();

	}

}
