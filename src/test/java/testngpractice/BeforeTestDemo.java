package testngpractice;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class BeforeTestDemo {

	WebDriver  driver;
	@BeforeTest
	void openApp() {
		
		System.out.println("Open app---");
		
	}
	@Test(priority=2)
	void testLogo() throws InterruptedException {
		
		System.out.println("Logo display---");
	}
}
