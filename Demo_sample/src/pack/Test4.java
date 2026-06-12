package pack;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Test4 {
  @Test
  public void f() {
	  WebDriver driver=new ChromeDriver();
		driver.get("https://Amazon.in");              //loginpage
	

		
		driver.findElement(By.id("twotabsearchtextbox")).sendKeys("laptop");
		
		
  }
}
