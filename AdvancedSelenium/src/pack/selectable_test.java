package pack;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

public class selectable_test {
	@Test
	public void show() throws InterruptedException
	{
	
	WebDriver driver=new FirefoxDriver();
	driver.manage().window().maximize();

	driver.get( "https://jqueryui.com/selectable/");
	Thread.sleep(3000);
	
	//switch to frame
	driver.switchTo().frame(driver.findElement(By.className("demo-frame")));
	
	//locate all selectable list items
	List<WebElement> items = driver.findElements(By.cssSelector("#selectable li"));
	
	//create actions class object for mouse interactions
	Actions actions = new Actions(driver);
	
	//click and drag from item1 to item4
	//continous selection click and hold movetoelement used
	//actions.clickAndHold(items.get(0));   //item1-->start element
//    actions.moveToElement(items.get(3));    //item4-->end
//    actions.release();
 //   actions.perform();
	
	
	//non continous selection,use CTRL key+click()
	
	
    
    WebElement item2=items.get(1);
    WebElement item3=items.get(4);
    WebElement item6=items.get(5);
    
    actions.keyDown(org.openqa.selenium.Keys.CONTROL)  //use actions with controlkey for continuos selection,hold
    .click(item2)
    .click(item3)
    .click(item6)
    .keyUp(org.openqa.selenium.Keys.CONTROL)   //release the key using key up
    .build()
    .perform();
    Thread.sleep(5000);
    

}}
