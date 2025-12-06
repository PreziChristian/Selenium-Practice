package practice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;


import io.github.bonigarcia.wdm.WebDriverManager;

public class FirstSample implements URLNames{

	public static void main(String[] args) throws InterruptedException {
		
		//set webdriver
		WebDriverManager.chromedriver().setup();
		
		WebDriver driver=new ChromeDriver();
		driver.get(bytelong);
		driver.manage().window().maximize();
		Thread.sleep(3000);
		System.out.println(driver.getTitle());
		System.out.println(driver.getCurrentUrl());
		System.out.println(driver.getPageSource());
		
		
		WebElement  textbox = driver.findElement(By.id("form-field-name"));
		textbox.sendKeys("Prezi");
		
		WebElement lastname=driver.findElement(By.id("form-field-field_926758f"));
		lastname.sendKeys("Christian");
		
		WebElement company=driver.findElement(By.id("form-field-field_93d26e9"));
		company.sendKeys("Byte long");
		
		WebElement email=driver.findElement(By.id("form-field-email"));
		email.sendKeys("prezichristiann@gmail.com");
		
		WebElement about=driver.findElement(By.id("form-field-message"));
		about.sendKeys("Byte Long");
		
		WebElement buttonsub=driver.findElement(By.xpath("//button[@type='submit']"));
		buttonsub.submit();
		
		
		
		
		//driver.close();

	}

}
