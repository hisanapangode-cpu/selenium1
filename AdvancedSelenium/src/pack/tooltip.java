package pack;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

public class tooltip {
	@Test
	public void show() throws 	InterruptedException
	{
	
	WebDriver driver=new FirefoxDriver();
	driver.manage().window().maximize();

	//driver.manage().window().maximize();

	driver.get("https://jqueryui.com/tooltip"
			+ "");

	driver.switchTo().frame(driver.findElement(By.className("demo-frame")));

	WebElement ageInput =
	driver.findElement(By.id("age"));

	Actions actions = new Actions(driver);
	actions.moveToElement(ageInput).perform();          //MOUSE EVENT HANDLE...
	
	
	Thread.sleep(6000);
	String tooltiptext=ageInput.getAttribute("title");
	
	System.out.println("Tooltip text:"+	tooltiptext);

}}
