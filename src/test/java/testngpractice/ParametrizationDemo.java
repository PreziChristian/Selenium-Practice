package testngpractice;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;



public class ParametrizationDemo {
	
	
	WebDriver driver;
	
	@Test
	@Parameters({"browser"})
	void openApp(String name) {
		
		switch(name) {
		
		case "chrome":
			driver=new ChromeDriver();
			break;
		case "edge":
			driver=new EdgeDriver();
			break;
		case "firefox":
			driver=new FirefoxDriver();
			break;
		default: 
			System.out.println("Not browser matching");
			break;
		}
		
		
		driver.get("https://tools.bytelong.com/");
		driver.manage().window().maximize();
	}

}
