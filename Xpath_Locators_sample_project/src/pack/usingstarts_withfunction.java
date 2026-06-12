package pack;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;

public class usingstarts_withfunction {
  @Test
  public void f() throws InterruptedException {
	  WebDriver driver=new FirefoxDriver();
	 
	  
	  driver.get("http://www.amazon.in");
	  Thread.sleep(5000);
	  driver.findElement(By.xpath("//a[contains(text(),'Deals')]")).click();
	  //partial value using contains
	  
  }
}
