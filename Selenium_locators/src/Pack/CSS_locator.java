package Pack;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;

public class CSS_locator {
  @Test
  public void f() {
	  
	  WebDriver driver=new FirefoxDriver();
	  //NAVIGATE
	  driver.get("https://www.facebook.com");
	  
	  //id locator--->css locator
	  driver.findElement(By.cssSelector("email")).sendKeys("admin");
	  
	   }}