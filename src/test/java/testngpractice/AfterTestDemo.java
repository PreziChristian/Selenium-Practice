package testngpractice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterTest;
import org.testng.annotations.Test;

public class AfterTestDemo {

	
	@Test(priority=3)
	void testLogin() throws InterruptedException {
		
		System.out.println("Login---");
	}
	
	@AfterTest
	void closeApp() throws InterruptedException {
		
		System.out.println("close---");
	}
}
