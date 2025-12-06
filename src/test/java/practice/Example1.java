package practice;

import java.io.File;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

public class Example1 {


	
	public static void main(String[] args) {
	
		Example1 ex=new Example1();
		Setup.setup("chrome");
		ex.fetchElement();
		ex.textInputData();
		
		try {
			Thread.sleep(3000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		Setup.driver.quit();
		

	}
	
	WebElement textInput;
	WebElement password;
	WebElement textarea;
	WebElement disable,readonly;
	WebElement dropdown;
	List<WebElement> secDropdown;
	WebElement text,filechoose;
	List<WebElement> checkbox;
	List<WebElement> radio;
	WebElement color,date,range;
	
	public void fetchElement() {
		
		textInput=Setup.driver.findElement(By.id("my-text-id"));
		password=Setup.driver.findElement(By.name("my-password"));
		textarea=Setup.driver.findElement(By.name("my-textarea"));
		disable=Setup.driver.findElement(By.name("my-disabled"));
		readonly=Setup.driver.findElement(By.name("my-readonly"));
		dropdown= Setup.driver.findElement(By.name("my-select"));
		secDropdown=Setup.driver.findElements(By.xpath("//datalist[@id='my-options']/child::option"));
		text=Setup.driver.findElement(By.name("my-datalist"));
		filechoose= Setup.driver.findElement(By.name("my-file"));
		checkbox=Setup.driver.findElements(By.name("my-check"));
		radio=Setup.driver.findElements(By.name("my-radio"));
		color=Setup.driver.findElement(By.name("my-colors"));
		date=Setup.driver.findElement(By.name("my-date"));
		range=Setup.driver.findElement(By.name("my-range"));
	}
	
	public void textInputData() {
		textInput.sendKeys("Hellloo");
		password.sendKeys("Prezi123");
		textarea.sendKeys("Hello i am testing this site using automation");
		
		System.out.println(disable.isEnabled());
		readonly.sendKeys("Hello");
		
	
		System.out.println(readonly.getAttribute("readonly"));
		
		Select select =new Select(dropdown);
		List<WebElement> alloptions= select.getOptions();
		
		alloptions.get(2).click();
		
		for(WebElement option: alloptions) {
			System.out.println(option.getAttribute("value"));
			
			System.out.println(option.isSelected());
			
		}
		
		
		String selectvalue= secDropdown.get(2).getAttribute("value");
		text.sendKeys(selectvalue);
		
		//For Second Drop down
	
		for(WebElement option:  secDropdown) {
			System.out.println(option.getAttribute("value"));
		}
		
	
		// For file select
		
		String path = "C:\\Users\\Admin\\Desktop\\99yatra_doc_final.pdf";
		File file = new File(path);
		filechoose.sendKeys(file.getAbsolutePath());
	
		
		
		// for checkbox
		
		System.out.println(checkbox.get(0).isSelected());
		for(WebElement ch:checkbox) {
			
			if(!ch.isSelected()) {
			ch.click();
			}
			System.out.println(ch.isSelected());
			try {
		        String labelText = ch.findElement(By.xpath("parent::label")).getText();
		        System.out.println("Label: " + labelText);
		    } catch (Exception e) {
		        System.out.println("Label not found for this checkbox");
		    }
		}
		
		
		//for radio button

		for(WebElement rd:radio)
		{
			if(!rd.isSelected()) {
				System.out.println("---");
				rd.click();
			}
			System.out.println(rd.isSelected());
			
			
			try {
				String lable= rd.findElement(By.xpath("parent::label")).getText();
				System.out.println(lable);
			}
			catch(Exception e) {
				System.out.println(e);
			}
		}
		
		
		
		//for Colour picker
		
		
		
		//color.click();
		color.sendKeys("#00000");
		
		
		//for date picker
		
		date.sendKeys("07/16/2001");
		
		//for slider
		
		
		for(int i=0;i<2;i++) {
			range.sendKeys(Keys.ARROW_RIGHT);
		}
		
		System.out.println("range value"+range.getAttribute("value"));
		
	}
	


	
	
}
