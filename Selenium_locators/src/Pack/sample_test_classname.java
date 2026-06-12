package Pack;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;

public class sample_test_classname {
  @Test
  public void f() throws InterruptedException {
	  
		 
	  WebDriver driver=new FirefoxDriver();
	  driver.get("http://www.google.com");
	  
	  WebElement searchbox=driver.findElement(By.className("gLFyf"));
	  
	  searchbox.sendKeys("selenium");
	  
	  Thread.sleep(5000);
	  searchbox.sendKeys(Keys.ENTER);
	  
	  
  }
}
