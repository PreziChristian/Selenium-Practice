package practice;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AlertHandlingEx {

	public static void main(String[] args) throws InterruptedException {
	
		
		WebDriver driver= new ChromeDriver();
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		String mainWindow = driver.getWindowHandle();
		//Noraml alert
		WebElement text= driver.findElement(By.xpath("//p[@id='demo']"));
		
		driver.findElement(By.id("alertBtn")).click();
		
		Alert alert= driver.switchTo().alert();
		alert.accept();
		Thread.sleep(6000);
		
		
		
		//Confirmation alert
		
		driver.findElement(By.id("confirmBtn")).click();
		
		Alert alert1= driver.switchTo().alert();
		alert1.dismiss();
		Thread.sleep(6000);
		System.out.println(text.getText());
		
		
		//Prompt Alert
		
		driver.findElement(By.id("promptBtn")).click();
		Alert alert2=driver.switchTo().alert();
		alert2.sendKeys("Prezi");
		alert2.accept();
		System.out.println(text.getText());
		Thread.sleep(6000);
		
		
//		driver.findElement(By.xpath("//button[normalize-space()='New Tab']")).click();
//		Thread.sleep(6000);
//		driver.switchTo().window(mainWindow);
//		Thread.sleep(6000);
		
	
		
		driver.quit();
		
	}

}
