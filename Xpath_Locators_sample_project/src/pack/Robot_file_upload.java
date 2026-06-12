package pack;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
public class Robot_file_upload {
	WebDriver driver;

  @ BeforeTest 
  public void f() {
  
	   driver=new FirefoxDriver();
	  driver.manage().window().maximize();
	//  driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	  driver.get("https://online2pdf.com/");
	  
  }
@Test
public void choosefilerobo() throws AWTException, InterruptedException {
	JavascriptExecutor js = (JavascriptExecutor) driver;
	js.executeScript("window.scrollBy(0,700)");
	WebElement selectfiles=driver.findElement(By.xpath("//html/body/div[3]/table/tbody/tr[1]/td/div[5]/table/tbody/tr[1]/td[1]/div/div[7]/form/div[1]/div[1]/div/div/div[1]/table/tbody/tr/td/div[1]/button"));
	selectfiles.click();
//	Actions a=new Actions(driver);
//	a.moveToElement(selectfiles).click().build().perform();
	
//	StringSelection sel = new StringSelection("file:///C:/manual/chap_11_notes.pdf");
//	Toolkit.getDefaultToolkit().getSystemClipboard().setContents(sel, null);

	
//	Robot robot = new Robot();
//	Thread.sleep(1000);
	
//	robot.keyPress(java.awt.event.KeyEvent.VK_CONTROL);
//	robot.keyPress(java.awt.event.KeyEvent.VK_V);
	
//	robot.keyPress(java.awt.event.KeyEvent.VK_CONTROL);
//	robot.keyPress(java.awt.event.KeyEvent.VK_V);
	
//	robot.keyPress(java.awt.event.KeyEvent.VK_ENTER);
//	robot.keyPress(java.awt.event.KeyEvent.VK_ENTER);
}
}






