package pack;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;

public class Robot_demo {
  @Test
  public void f() throws AWTException, InterruptedException {
	  
	  WebDriver driver=new FirefoxDriver();
	  driver.manage().window().maximize();
	  driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	  driver.get("http://www.amazon.in");
	  Thread.sleep(10000);
	  
	  Robot robot = new Robot();
	  robot.keyPress(KeyEvent.VK_TAB);
	  System.out.println("clicking tab key1");
	   Thread.sleep(10000);
	  
	  robot.keyPress(KeyEvent.VK_TAB);
	  System.out.println("clicking tab key2");
	  robot.keyPress(KeyEvent.VK_TAB);
	  System.out.println("clicking tab key3");
	  Thread.sleep(10000);
	  
	  robot.keyPress(KeyEvent.VK_TAB);
	  System.out.println("clicking tab key4");
	  Thread.sleep(10000);
	  
	  robot.mouseMove(30, 100);
	  Thread.sleep(10000);
	  System.out.println("mouse moved coordinates 30,100");
	  
	    }
}
