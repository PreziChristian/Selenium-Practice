package practice;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class TableHandling {

	public static void main(String[] args) {
		WebDriver driver= new ChromeDriver();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
		
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		
		int size=driver.findElements(By.xpath("//table[@name='BookTable']//tr")).size();
		
		int colsize=driver.findElements(By.xpath("//table[@name='BookTable']//tr[2]//td")).size();
		for(int i=2;i<=size;i++) {
			
			for(int j=1;j<=colsize;j++) {
				System.out.print(driver.findElement(By.xpath("//table[@name='BookTable']//tr["+i+"]//td["+j+"]")).getText()+"\t\t");
				
			}
			
			System.out.println(" ");
		}
		
		
		
	
		
		driver.quit();
	}

}
