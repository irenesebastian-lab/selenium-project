package selenium_pkg;

import org.openqa.selenium.chrome.ChromeDriver;

public class Facebook
{

	public static void main(String[] args) 
	{
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();
		
		String actualtitle = driver.getTitle();		//used to retrieve title from  the page 
		String exptitle = "Facebook";
		
		System.out.println("actual title is " + actualtitle);
	
		if(actualtitle .equals (exptitle))
		{
			System.out.println("Title matched");
		}
		else
		{
			System.out.println("Not matched");
		}
		
			driver.quit();

	}

}
