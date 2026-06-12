package pack;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class implicit_wait {
  @Test
  public void f() {
	  
	  WebDriver driver = new ChromeDriver();      //LAUNCH A BROWSER
	  
	  driver.manage().window().maximize();        //MAXIMIZE WINDOW
	  
	  driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));   //SET IMPLICIT WAIT
	  
	  driver.get("https://www.google.com");
	  
	  //IT WILL WAIT UP TO 10 SECONDS FOR THE ELEMENT APPEAR
	  driver.findElement(By.name("q")).sendKeys("Selenium waits example");
	  
  }
}
