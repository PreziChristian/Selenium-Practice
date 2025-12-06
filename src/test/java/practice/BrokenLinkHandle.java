package practice;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class BrokenLinkHandle {

	public static void main(String[] args) throws IOException {
WebDriver driver= new ChromeDriver();
		
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
		
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		
		List<WebElement> links=driver.findElements(By.xpath("//div[@id='broken-links']//a"));
		
		System.out.println(links.size());
		
		for(WebElement linkElement:links) {
		String hrefvalue=	linkElement.getAttribute("href");
		
		if(hrefvalue==null || hrefvalue.isEmpty()) {
			System.out.println("not possible to check");
			continue;
		}
		
		//hit url to server
		
		URL linkurl=new URL(hrefvalue);
		HttpURLConnection con= (HttpURLConnection) linkurl.openConnection();          //open connection to server
		
		con.connect();   //connect to server   and sent request to the server
		
		if(con.getResponseCode()>=400) {
			System.out.println("Broken Link");
		}
		else {
			System.out.println("Not broken Link");
		}
		
		
		}
	}

}
