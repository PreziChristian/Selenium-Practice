package testngpractice;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class SoftAssertionDemo {

	WebDriver driver;
	@BeforeMethod
	void openApp() {
		
		driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.manage().window().maximize();
	}
	
	@Test
	void testLoginText() {
		String expected_result= "Login";
		String actual_result= driver.findElement(By.xpath("//h5[normalize-space()='Login']")).getText();
		
		SoftAssert sa= new SoftAssert();
		sa.assertEquals(expected_result, actual_result);
		
		sa.assertAll();						//compalsory
	}
	
	@AfterMethod
	void closeApp() {
		driver.quit();
	}
}
