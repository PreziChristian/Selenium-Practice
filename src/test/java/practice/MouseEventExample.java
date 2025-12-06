package practice;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class MouseEventExample {

	public static void main(String[] args) {
		WebDriver driver= new ChromeDriver();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
		
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		
		Actions act=new Actions(driver);
		
		//hover event
		WebElement btn_hover=driver.findElement(By.xpath("//button[@class='dropbtn']"));
		WebElement mobile=driver.findElement(By.xpath("//button[@class='dropbtn']/following-sibling::div/a[1]"));
		act.moveToElement(btn_hover).moveToElement(mobile).click().perform();		
	
		
		//Double-click event
		
		WebElement box1= driver.findElement(By.xpath("//input[@id='field1']"));
		WebElement box2= driver.findElement(By.xpath("//input[@id='field2']"));
		WebElement btn_dblclick= driver.findElement(By.xpath("//button[normalize-space()='Copy Text']"));
		
		box1.clear();
		box1.sendKeys("Hello prezi");
		act.doubleClick(btn_dblclick).perform();
		System.out.println(box2.getAttribute("value"));
			
		
		//Drag and drop
		
		WebElement source=driver.findElement(By.xpath("//div[@id='draggable']"));
		WebElement des=driver.findElement(By.xpath("//div[@id='droppable']"));
		
		act.dragAndDrop(source, des).perform();

	}

}
