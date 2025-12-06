package practice;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class FileUploadExample {

	public static void main(String[] args) throws InterruptedException {
		
		ChromeOptions options= new ChromeOptions();
		
		//in headless mode
		//options.addArguments("--headless=new");
		
		
		//in incognito 
		
		options.addArguments("--incognito");
		
		
		//remove " chrome is being controllby automated test software"
		
		options.setExperimentalOption("excludeSwitches", new  String[] {"enable-automation"});
		WebDriver driver= new ChromeDriver(options);
		
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
		
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		 String file1 = "C:\\Users\\Admin\\Downloads\\Investing (1).png";
	        String file2 = "C:\\Users\\Admin\\Desktop\\e.txt";
		
		
		driver.findElement(By.xpath("//input[@id='singleFileInput']")).sendKeys(file1);
		
		driver.findElement(By.xpath("//button[normalize-space()='Upload Single File']")).click();
		
		Thread.sleep(4000);
		
		driver.findElement(By.xpath("//input[@id='multipleFilesInput']")).sendKeys(file1+"\n"+file2);
		driver.findElement(By.xpath("//button[normalize-space()='Upload Multiple Files']")).click();
		
		System.out.println("done");
	}

}
