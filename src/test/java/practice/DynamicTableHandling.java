package practice;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class DynamicTableHandling {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver= new ChromeDriver();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
		
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
	
		int pageSize=driver.findElements(By.xpath("//ul[@id='pagination']//li")).size();
		//int rowsize= driver.findElements(By.xpath("//table[@id='productTable']//tr")).size();
		
		int colsize=driver.findElements(By.xpath("//table[@id='productTable']//tr[1]//td")).size();
		
		
		

		for(int p=1;p<=pageSize;p++) {
			
			driver.findElement(By.xpath("//ul[@id='pagination']//li["+p+"]//a")).click();
			Thread.sleep(4000);
			
			
			
			for(int i=1;i<=5;i++) {
				
				
				for(int j=1;j<=colsize;j++) {
					if(j==4) {
						driver.findElement(By.xpath("//table[@id='productTable']//tr["+i+"]//td["+j+"]//input")).click();
					}
					else {
						System.out.print(driver.findElement(By.xpath("//table[@id='productTable']//tr["+i+"]//td["+j+"]")).getText());
					}
				}
				System.out.println(" ");
			}
		}
	
	
		driver.quit();
	}
	
}
