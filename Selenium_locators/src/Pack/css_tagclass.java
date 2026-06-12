package Pack;

//SELENIUM TAG AND CLASS

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;

public class css_tagclass {
  @Test
  public void f() {
	  
	  
	  WebDriver driver=new FirefoxDriver();
	  //NAVIGATE
driver.get("http://www.google.com");
//classname->css selector
driver.findElement(By.cssSelector("textarea.gLFyf")).sendKeys("java");//tag.class
  }
}
