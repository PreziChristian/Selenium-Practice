package practice;

import java.io.File;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ScreenShotExample {

	public static void main(String[] args) {
	
		WebDriver driver= new ChromeDriver();
		
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
		
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		
		String projectPath= System.getProperty("user.dir");
		System.out.println(projectPath);

		TakesScreenshot ts= (TakesScreenshot) driver;
		
		// For full screen shot
		/* File sourceFile=ts.getScreenshotAs(OutputType.FILE);
		
		File destination= new File(projectPath+"\\screenshots\\first.png");
		
		sourceFile.renameTo(destination);
		System.out.println(destination);
		*/
		
		// for particular section screenshot
		
		WebElement section= driver.findElement(By.xpath("//div[@class='region-inner footer-inner']"));
		
		File sourcefile= section.getScreenshotAs(OutputType.FILE);
File destination= new File(projectPath+"\\screenshots\\section.png");
		
sourcefile.renameTo(destination);
		
		
	}

}
