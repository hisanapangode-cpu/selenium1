package Pack;
//TAG AND ATTRIBUTE

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;

public class demo {
  @Test
  public void f() {
	  
	  WebDriver driver=new FirefoxDriver();
	  //NAVIGATE
	  driver.get("https://www.facebook.com");
	  //CSS--->BY ATTRIBUTE
	  //Atag([id='']
	 driver.findElement(By.cssSelector("input[name='email']")).sendKeys("admin");
  }
}
