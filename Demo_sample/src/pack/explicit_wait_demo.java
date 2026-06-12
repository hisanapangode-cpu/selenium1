package pack;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

public class explicit_wait_demo {
	WebDriverWait wait;
  @Test
  public void f() {
	  


WebDriver driver=new FirefoxDriver();
		 wait=new WebDriverWait(driver,Duration.ofSeconds(20));
		
		driver.get("https://opensource-demo.orangehrmlive.com/");
		
		 WebElement username = wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("username")));
	        WebElement password = wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("password")));
username.sendKeys("Admin");
	        password.sendKeys("admin123");
  }
}
