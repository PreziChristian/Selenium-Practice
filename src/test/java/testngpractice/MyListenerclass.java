package testngpractice;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;


public class MyListenerclass implements ITestListener{
	 public  void onTestStart(ITestResult result) {
		    System.out.println("Test started.........");
		  }
	
	
	public  void onTestSuccess(ITestResult result) {
		System.out.println("Test passed.........");
	  }
	
	public void onTestFailure(ITestResult result) {
		System.out.println("Test Fail.........");
	  }
	
	public void onTestSkipped(ITestResult result) {
		System.out.println("Test skipp.........");
		  }
	 
	public void onStart(ITestContext context) {
		System.out.println("Test execution started.........");
		  }
	  
	public void onFinish(ITestContext context) {
		System.out.println("Test execution is finish.........");
		  }
}
