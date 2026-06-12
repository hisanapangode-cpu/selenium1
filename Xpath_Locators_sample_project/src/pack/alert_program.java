package pack;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;

public class alert_program {
  @Test
  public void f() throws InterruptedException {
	  
	  WebDriver driver=new FirefoxDriver();
	  driver.manage().window().maximize();
	  driver.get("https://demo.guru99.com/test/delete_customer.php");
	 driver.findElement(By.name("submit")).click();
	 
	 //SWITCHING TO ALERT
	 
	 Alert alert=driver.switchTo().alert();
	 
	 //CAPTURING THE ALERT MESSAGE
	 
	 String alertmessage=driver.switchTo().alert().getText();
	 System.out.println("alertmessage is"+alertmessage);
	 Thread.sleep(5000);
	 alert.accept();
	 
	 
	 Thread.sleep(5000);
	 alert=driver.switchTo().alert();
	 alertmessage=driver.switchTo().alert().getText();
	 System.out.println("alertmessage is"+alertmessage);
	 alert.accept();
	 
  }
}
