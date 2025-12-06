package practice;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.ie.InternetExplorerDriver;

public class Setup {

		static WebDriver driver=null;
	
	public static void setup(String browserName) {
		
		if(browserName.equalsIgnoreCase("chrome")) {
		driver= new ChromeDriver();
				
		}
		else if(browserName.equalsIgnoreCase("firefox")) {
			driver=new  FirefoxDriver();
		}
		else if(browserName.equalsIgnoreCase("internet explorer")) {
			driver=new InternetExplorerDriver();
		}
		
		driver.get(URLNames.webform);
		driver.manage().window().maximize();
		
	}
}
