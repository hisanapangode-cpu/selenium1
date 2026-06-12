package pack;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;

public class getattribute_test {


@Test
	public void show() throws InterruptedException
	{
	
	WebDriver driver=new FirefoxDriver();
	driver.manage().window().maximize();

	driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
	Thread.sleep(3000);

	WebElement username =	driver.findElement(By.name("username"));

	String placehoder = username.getAttribute("placeholder");
	System.out.println("placeholder is: " + placehoder);

	if (placehoder.equals("Username")) {
	System.out.println("placeholder is valid!");
	} else {
	System.out.println("placeholder is not valid!");
	}
	// driver.quit();

}
}


