package testngpractice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;


@Listeners(testngpractice.MyListenerclass.class)
public class MyListenerTestClass {
	WebDriver driver;
	
	
	@BeforeClass
	void openApp() {
		driver= new ChromeDriver();
		driver.get("https://tools.bytelong.com/");
		driver.manage().window().maximize();
		
	}
	
	@Test
	void testLogo() {
		
		boolean isdisplay=driver.findElement(By.xpath("//span[contains(@class,'bg-gradient-to-r ')]")).isDisplayed();
		
		Assert.assertEquals(isdisplay, true);
		
	}
	
	
	@Test
	void testButton() {
		boolean isdiaplay=  driver.findElement(By.xpath("//a[normalize-space()='Text to Base64']")).isDisplayed();
		Assert.assertEquals(isdiaplay, false);
	}
	
	@Test(dependsOnMethods = {"testButton"})
	void testClick() {
		 driver.findElement(By.xpath("//a[normalize-space()='Text to Base64']")).click();
		
		 
	}
	
	
	@AfterClass
	void closeApp() {
		
		driver.quit();
	}
	

	
	 
}
