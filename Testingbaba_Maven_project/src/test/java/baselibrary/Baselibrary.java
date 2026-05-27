package baselibrary;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Baselibrary {
	
	public static WebDriver driver;
	@Test
	public void LaunchUrl()
	{
		//WebDriverManager.chromedriver().setup();
		 driver=new ChromeDriver();
		driver.get("https://testingbaba.com/old/");
		driver.manage().window().maximize();	
	}
	@AfterTest
	public void close()
	{
		driver.close();
	}

}
