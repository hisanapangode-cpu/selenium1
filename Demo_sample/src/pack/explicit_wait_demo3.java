package pack;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
//import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

public class explicit_wait_demo3 {
 WebDriver driver;
 
	  //WebDriverWait wait;
	@Test
	public void launchbrowser() {
		
	     //System.setProperty("webdriver.gecko.driver","C:\\Users\\Faculty 1\\Desktop\\selenium\\geckodriver-v0.34.0-win64\\geckodriver.exe");
		  driver=new FirefoxDriver();
		
		driver.get("https://opensource-demo.orangehrmlive.com/");
		
		

WebElement username = waitForElement(By.name("username"),10);
WebElement password = waitForElement(By.name("password"),20);
WebElement loginBtn = waitForElement(By.xpath("//button[@type='submit']"),30);

	        username.sendKeys("Admin");
	        password.sendKeys("admin123");
	        loginBtn.click();
	}
	private WebElement waitForElement(By locator,int timeInSeconds) {
		// TODO Auto-generated method stub
		
		
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(timeInSeconds));

		return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
	}

  }

