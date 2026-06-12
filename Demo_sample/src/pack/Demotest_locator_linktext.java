package pack;

import org.openqa.selenium.By;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;

public class Demotest_locator_linktext {
  @Test
  public void launchbrowser()throws InterruptedException {
	  FirefoxDriver driver=new FirefoxDriver();
	  
	  //NAVIGATE
	  driver.get("http://www.amazon.in");
	  Thread.sleep(5000);
	  String tag=driver.findElement(By.name("field-keywords")).getTagName();
	  System.out.println("tag name is"+tag);
	 driver.findElement(By.linkText("Today's Deals")).click();
	 driver.findElement(By.partialLinkText("Toda")).click();
	 //here finds all <a> tags on the page
	 //Returns a list
	  
	  
	  
  }
}

