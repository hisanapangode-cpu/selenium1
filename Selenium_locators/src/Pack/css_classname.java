package Pack;
//CSS SELECTOR CLASS NAME

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;

public class css_classname {
  @Test
  public void f() {
	  
	  
	  WebDriver driver=new FirefoxDriver();
	  //NAVIGATE
	  driver.get("http://www.google.com");
	  		driver.findElement(By.cssSelector(".gLFyf")).sendKeys("java");

  }
}
