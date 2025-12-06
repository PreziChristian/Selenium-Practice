package practice;

import java.time.Duration;
import java.util.function.Function;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Wait;

public class FluentWaitExample {

	public static void main(String[] args) {
WebDriver driver=new ChromeDriver();
		

 //declaration
	Wait<WebDriver> mywait= new FluentWait<WebDriver>(driver).
			withTimeout(Duration.ofSeconds(20)).
			pollingEvery(Duration.ofSeconds(5)).
			ignoring(NoSuchElementException.class);

	driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.manage().window().maximize();
		
		WebElement admin= mywait.until(new Function<WebDriver, WebElement>(){

		
			public WebElement apply(WebDriver t) {
				// TODO Auto-generated method stub
				return driver.findElement(By.name("username"));
			}
			
		});
		admin.sendKeys("aaddm");
		driver.close();
	}

}
