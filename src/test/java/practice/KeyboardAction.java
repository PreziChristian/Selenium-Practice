package practice;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class KeyboardAction {

	public static void main(String[] args) {
		
		WebDriver driver= new ChromeDriver();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
		
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		Actions act=new Actions(driver);
		
		
		WebElement leftside= driver.findElement(By.xpath("//div[@id='HTML7']//span[1]"));
		WebElement rightSide= driver.findElement(By.xpath("//div[@id='HTML7']//span[2]"));
		
		System.out.println(leftside.getLocation());
		System.out.println(rightSide.getLocation());
		
		act.dragAndDropBy(leftside, 10, 0).perform();
		act.dragAndDropBy(rightSide, -10, 0).perform();
		
		System.out.println(leftside.getLocation());
		System.out.println(rightSide.getLocation());
		
	}
	
	
	
}
