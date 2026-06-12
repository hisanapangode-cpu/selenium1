package pack;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;

public class Absolute_relative_xpath {
  @Test
  public void f() throws InterruptedException {
	  
	  WebDriver driver=new FirefoxDriver();
	  //NAVIGATE
driver.get("http://www.amazon.in");

Thread.sleep(5000);
//driver.findElement(By.xpath("/html/body/div[1]/header/div/div[1]/div[2]/div/form/div[2]/div[1]/input")).sendKeys("samsung");
//ABSOLUTE XPATH
//INSPECT--->COPY FULL XPATH--->PASTE


driver.findElement(By.xpath("//input[@id='twotabsearchtextbox']")).sendKeys("mobile"); 
//RELATIVE XPATH
//BASIC
//SELECT ID VALUE /NAME/ATTRIBUTE VALUE--->COPY XPATH--->PASTE
  }
}
