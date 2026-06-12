package pack;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

public class tooltip_dynamic {
	@Test
	public void show() throws InterruptedException
	{
		System.out.println("hello");
		  WebDriver driver=new FirefoxDriver();
		  driver.manage().window().maximize();
		driver.get("https://jqueryui.com/tooltip");
		driver.switchTo().frame(driver.findElement(By.className("demo-frame")));
		WebElement ageInput=driver.findElement(By.id("age"));
		
		Actions actions = new Actions(driver);
		actions.moveToElement(ageInput).perform(); //mouse event handle
		
		Thread.sleep(5000);
		String tooltiptext=ageInput.getAttribute("title");
		Thread.sleep(5000);
		System.out.println("Tooltip text:"+ tooltiptext);
		

}}
