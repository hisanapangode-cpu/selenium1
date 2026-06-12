package pack;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;

public class usingstarts_withjava {
  @Test
  public void f() throws InterruptedException {
	  WebDriver driver=new FirefoxDriver();
	  Thread.sleep(5000);
	  
	  driver.get("http://www.facebook.com");
	  driver.findElement(By.xpath("//input[starts-with(@name,'pass')]")).sendKeys("abcd");
	  
  }
}
