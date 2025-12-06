package practice;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class CheckboxHandlingEx {

	public static void main(String[] args) {
	
		
		WebDriver driver=new ChromeDriver();
		
		driver.get("https://testautomationpractice.blogspot.com/");
				
		driver.manage().window().maximize();
		
		List<WebElement> checkboxes= driver.findElements(By.xpath("//input[@type='checkbox' and @class='form-check-input']"));
		
		
		//all checkbox selected
//		for(WebElement ch:checkboxes) {
//			ch.click();
//		}
		
		
		// particular select
		
		
		for(int i=0;i<3;i++) {
			
			checkboxes.get(i).click();
			System.out.println(checkboxes.get(i).findElement(By.xpath("following-sibling::label")).getText());
		}
		
		for(int i=0;i<checkboxes.size();i++) {
			
			if(checkboxes.get(i).isSelected()) {
				checkboxes.get(i).click();
				
			}
			
		}
		
	
	}

}
