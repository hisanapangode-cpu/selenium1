package Pack;
//SELENIUM ID PROGRAM
//SAMPLE TEST ID

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

public class Sample_test {
  @Test
  public void f() {
	  
	 
	  WebDriver driver=new FirefoxDriver();
	  driver.get("http://www.saucedemo.com");
	  
	driver.findElement(By.id("user-name")).sendKeys("standard_user");
	driver.findElement(By.name("password")).sendKeys("secret_sauce");
  }
}
