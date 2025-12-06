package practice;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class DropDownEx {

	public static void main(String[] args) {
		WebDriver driver= new ChromeDriver();
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		WebDriverWait  wait= new WebDriverWait(driver, Duration.ofSeconds(4));
	
		// for normal dropdown
		WebElement ls= driver.findElement(By.xpath("//select[@id='country']"));
		
		//for all  elements
		
		Select select= new Select(ls);
		//by visibile text
		select.selectByVisibleText("Japan");
		
		
		//select by index
		select.selectByIndex(3);
		
		//select by value

		select.selectByValue("japan");
		
		for(WebElement wb:select.getOptions()) {
			
			System.out.println(wb.getText());
		}
		
		
		
		//colors drop down
		
		WebElement colors= driver.findElement(By.xpath("//select[@id='colors']"));
		Select selectcolors= new Select(colors);
		
		selectcolors.selectByValue("yellow");
		
		for(WebElement wb:selectcolors.getOptions()) {
			
			System.out.println(wb.getText());
		}
		

		WebElement animal= driver.findElement(By.xpath("//select[@id='animals']"));
		Select selectanimal= new Select(animal);
		
		selectanimal.selectByValue("dog");
		
		for(WebElement wb:selectanimal.getOptions()) {
			
			System.out.println(wb.getText());
		}
	
		
		
		//Scrolling Drop doown
		
		
		WebElement scroll= driver.findElement(By.xpath("//input[@id='comboBox']"));
		scroll.click();
	
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("dropdown")));
		
		List<WebElement> option = driver.findElements(By.xpath("//div[@id='dropdown']//child::div"));
		for(WebElement  o:option) {
			System.out.println(o.getText());
		}
		
	}

}
