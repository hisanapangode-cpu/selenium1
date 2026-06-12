package pack;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Facebooktest {
  @Test
  public void f() {
	  
		WebDriver driver=new ChromeDriver();
		driver.get("https://facebook.com/");
		driver.findElement(By.name("email")).sendKeys("admin");
		driver.findElement(By.name("pass")).sendKeys("admin");
	    driver.findElement(By.linkText("Forgotten password?")).click();    //by.linktext
	    //driver.close()       //IT CLOSE THE PARTICULAR PAGE
	    driver.quit();      //IT CLOSE ALL THE OPENED BROWSERS
	    
		
		
  }
}
