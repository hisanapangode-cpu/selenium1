package pack;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;

public class Framehandling_code {
	@Test
	public void show() throws InterruptedException
	{
		System.out.println("welcome to frame handling section");
		  WebDriver driver=new FirefoxDriver();
		driver.get("https://ui.vision/demo/webtest/frames/");
		Thread.sleep(5000);
		
		//switch to frame 1
		// //frame[@src='frame1.html'] only src available (id,name etc...are not available
		WebElement frame1=driver.findElement(By.xpath("//frame[@src='frame_1.html']"));
	driver.switchTo().frame(frame1);
	
	//text box in frame1
	
	//WebElement text1=driver.findElement(By.xpath("//input[@name='mytext1']"));
	
	
	

	WebElement text1=driver.findElement(By.xpath("//input[@name='mytext1']"));
	text1.sendKeys("selenium");
	
	////input[@name='mytext2']
	//driver is locked in frame1,use the below command
	driver.switchTo().defaultContent();  //go back to page
	
	//switch to second frame
	
	WebElement frame2=driver.findElement(By.xpath("//frame[@src='frame_2.html']"));
	    driver.switchTo().frame(frame2);
	    // //frame[@src='frame2.html']

	
	WebElement text2=driver.findElement(By.xpath("//input[@name='mytext2']"));
		text2.sendKeys("java");
		
		driver.switchTo().defaultContent();
		
		//switch to 3 frame
		
		WebElement frame3=driver.findElement(By.xpath("//frame[@src='frame_3.html']"));
		driver.switchTo().frame(frame3);
		
		WebElement text3=driver.findElement(By.xpath("//input[@name='mytext3']"));
		text3.sendKeys("git");
		
		//innerframe-->iframe(within frame3)-->use index
		
		driver.switchTo().frame(0);
		
		//https://docs.google.com/forms/d/1yfUq-GO9BEssafd6TvHhf0D6QLDVG3q5InwNE2FFFFQ/viewform?embedded=true
		//its iframe inside frame src
		//copy this path and open it in a new tab
		//inspect radio button,use that locator

	//	driver.findElement(By.xpath("/html/body/div/div[1]/form/div[2]/div[1]/div[2]/div[1]/div/div/div[2]/div[1]/div/span/div/div[2]/label/div/div[1]/div/div[3]/div")).click();
	
		Thread.sleep(5000);
		driver.findElement(By.xpath("/html/body/div/div[1]/form/div[2]/div[1]/div[2]/div[1]/div/div/div[2]/div[1]/div/span/div/div[1]/label/div/div[2]/div/span")).click();	

	}}
