package practice;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AutoCompleteDropDown {

	public static void main(String[] args) {


		WebDriver driver= new ChromeDriver();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
		
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		
		driver.findElement(By.xpath("//input[contains(@id,'Wikipedia1')]")).sendKeys("Selenium");
		
		driver.findElement(By.xpath("//input[@class='wikipedia-search-button']")).click();
		
		 List<WebElement> list= driver.findElements(By.xpath("//div[@class='wikipedia-search-results']//div"));
		
		 int size=list.size();
		 
		 for(int  i=1;i<=size;i++) {
			 
			 WebElement getItem= driver.findElement(By.xpath("//div[@id='Wikipedia1_wikipedia-search-results']//div["+i+"]//a"));
			 String name=getItem.getText();
			 if(name.equalsIgnoreCase("Selenium in biology")) {
				
				 
				 getItem.click();
			 }
			 
		 }
		

	}

}
