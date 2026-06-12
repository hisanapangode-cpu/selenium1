package pack;

import static org.testng.Assert.assertEquals;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

public class Alert_sample {
  @Test
  public void f() {
	  
	  WebDriver driver=new FirefoxDriver();
	  driver.manage().window().maximize();
	  driver.get("https://www.selenium.dev/documentation/webdriver/interactions/alerts/");
	  
	  //SIMPLE ALERT
	  JavascriptExecutor js =(JavascriptExecutor) driver;
	  //execute js for alert
	  js.executeScript("alert('Sample Alert');");
	  WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(30));
	  wait.until(ExpectedConditions.alertIsPresent());
	  
	  Alert alert = driver.switchTo().alert();
	  String text = alert.getText();
	  assertEquals(text,"Sample Alert");
	  //press the ok button
	  alert.accept();
	  
	  //CONFIRM
	  js.executeScript("confirm('Are you sure?');");
	  wait = new WebDriverWait(driver,Duration.ofSeconds(30));
	  alert = driver.switchTo().alert();
	  text = alert.getText();
	  assertEquals(text,"Are you sure?");
	  alert.dismiss();
	  
	  //PROMPT
	  js.executeScript("prompt('What is your name?');");
	  wait = new WebDriverWait(driver,Duration.ofSeconds(30));
	  wait.until(ExpectedConditions.alertIsPresent());
	  alert = driver.switchTo().alert();
	  text = alert.getText();
	  assertEquals(text,"What is your name?");
	  alert.sendKeys("Selenium");
  }
}
