package Pack;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;

public class linktext {
  @Test
  public void f() throws InterruptedException {
	  
	  WebDriver driver=new FirefoxDriver();
	  
	  //NAVIGATE
	  driver.get("http://www.amazon.in");
	  
	  Thread.sleep(5000);
	  
	  driver.findElement(By.linkText("Today's Deals")).click();
	  driver.findElement(By.partialLinkText("Toda")).click();
	  //here finds all <a> tags on the page
	  //Returns a list
	  
	  List<WebElement> links=driver.findElements(By.tagName("a"));
	  System.out.println("total links"+links.size());
	  //lists can loop through for each loop
	  
	  //for each loop 
	  for(WebElement link: links) {
		  System.out.println(link.getText());
	  }
	  
	  
	 
	  
  }
}
