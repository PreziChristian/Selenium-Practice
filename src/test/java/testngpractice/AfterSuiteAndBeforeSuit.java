package testngpractice;

import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;

public class AfterSuiteAndBeforeSuit {

	@BeforeSuite
	void beforeSuitMethod() {
		System.out.println("Before suit");
	}
	
	@AfterSuite
	void afterSuiteMethod() {
		System.out.println("After suit");
	}
}
