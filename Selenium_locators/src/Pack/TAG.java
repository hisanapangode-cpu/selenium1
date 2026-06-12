package Pack;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;

public class TAG {
  @Test
  public void f() throws InterruptedException {
	  
	  WebDriver driver=new FirefoxDriver();
	  driver.get("http://www.amazon.com");
	  
	  Thread.sleep(5000);
	  String tag=driver.findElement(By.name("field-keywords")).getTagName();
	  System.out.println("tag name is"+tag);
	  
	  
	  
  }
}
