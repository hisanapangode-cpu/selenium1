package pack;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;

public class Exception_Demotest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		  WebDriver driver=new FirefoxDriver();
		  driver.get("http://www.google.com");
		  
		  try {
			  WebElement Searchbox=driver.findElement(By.id("wrong_id"));
			  Searchbox.sendKeys("Selenium");
			  
		  }
		  catch(NoSuchElementException e) {
			  System.out.println("Element not found");
			  
		  }
		  
		  finally {
			  System.out.println("finally block is executed");
			  driver.close();
		  }
		  
		  

	}

}
