package testngpractice;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class DataProviderDemo {
	
	
	WebDriver driver;
	@BeforeClass
	void openApp() {
		
		driver= new ChromeDriver();
		driver.get("https://tools.bytelong.com/");
		driver.manage().window().maximize();
	}
	
	
	@Test(dataProvider = "dp")
	void testTitle(String name,String age) {
		
		System.out.println(name+" "+ age);
		
		
	}
	
	@AfterClass
	void closeApp() throws InterruptedException {
		
		Thread.sleep(5000);
		driver.quit();
	}
	
	
	@DataProvider(name="dp", indices = {1,2})
	Object[][] dataproviderMethod() {
		
		Object[][] data= {
		              {"Prezi","24"},{"Princy","18"},{"Prince","18"}};
		return data;
	}
}
