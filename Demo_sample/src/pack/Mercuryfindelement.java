package pack;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Mercuryfindelement {
  @Test
  public void f() {
	  
	  WebDriver driver=new ChromeDriver();
		driver.get("https://demo.guru99.com/test/newtours");
		driver.findElement(By.name("userName")).sendKeys("user");
		driver.findElement(By.name("password")).sendKeys("pass");
		driver.findElement(By.name("Submit")).click();
  }
}
