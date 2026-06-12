package testing_listner_pack;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
@Listeners(TestListener.class)         //Interface Class Extends
public class Testcases {
  @Test
  public void launchbrowser() throws InterruptedException {
	  WebDriver driver=new FirefoxDriver();
	  driver.get("http://www.amazon.in");
	  
	  JavascriptExecutor js = (JavascriptExecutor) driver;
	  js.executeScript("window.scrollBy,(0,400)");
	  
	  driver.findElement(By.xpath("//html/body/div[1]/div[1]/div[2]/div[2]/div/div[2]/div/div/div[2]/div/ul/li[4]/span/a/img/a")).click();
	  js.executeScript("window.scrollBy(0,700)");
	  Thread.sleep(4000);
	  System.out.println("end of testing listner class");
	  //didnt print because it has failed exception
	  }
  @Test
  public void demotest() {
	  System.out.println("This method to test passed");
  }
  
}
