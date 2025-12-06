package testngpractice;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class HardAssertionDemo {

	WebDriver driver;
	
	@Test
	void  demo() {
		
//		Assert.assertEquals("10", "20");		//fail
//		Assert.assertNotEquals(20, "Prezi");    //pass
//		
//		Assert.assertTrue(true);                //pass
//		Assert.assertFalse(true); 				//fail
		
		Assert.fail(); 							//fail
		
	}
	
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
		
		Assert.assertEquals(expected_result, actual_result);
	}
	
	void closeApp() {
		driver.quit();
	}
}
