package practice;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class JavaScriptExcecutorEx {

	public static void main(String[] args) throws InterruptedException {
	
		
		WebDriver driver= new ChromeDriver();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
		
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		
		WebElement name= driver.findElement(By.xpath("//input[@id='name']"));
		WebElement male=driver.findElement(By.xpath("//input[@id='male']"));
		
		JavascriptExecutor js= (JavascriptExecutor) driver;
		
		js.executeScript("arguments[0].setAttribute('value','Prezi')", name);
		js.executeScript("arguments[0].click()", male);
		
		
		//Scroll the  page using pixel
		
//		js.executeScript("window.scrollBy(0,55000)","");
//		System.out.println(js.executeScript("return window.pageYOffset"));
//		
//		WebElement scrolltext= driver.findElement(By.xpath("//h2[normalize-space()='Slider']"));
//		
//		js.executeScript("arguments[0].scrollIntoView();", scrolltext);
//		System.out.println(js.executeScript("return window.pageYOffset"));
//		
//		
//		
//		Thread.sleep(4000);
//		js.executeScript("window.scrollBy(0,document.body.scrollHeight)");		
		
		
		//Zoom 
		js.executeScript("document.body.style.zoom='50%'");
		
		
	
		
	}

}
