package pack;

import java.time.Duration;


import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import java.time.Duration;
public class Windowhandling_sample {

	@Test
	public void show() throws InterruptedException
	{
		System.out.println("hello");
		  WebDriver driver=new FirefoxDriver();
		driver.get("https://www.amazon.in");
		Thread.sleep(5000);
		WebElement searchbox= driver.findElement(By.id("twotabsearchtextbox"));
		searchbox.sendKeys("laptop");
		WebElement searchbutton= driver.findElement(By.id("nav-search-submit-button"));
		searchbutton.click();
		WebElement firstproduct= driver.findElement(By.xpath("//html/body/div[1]/div[1]/div[1]/div[1]/div/span[1]/div[1]/div[3]/div/div/div/div/span/div/div/div/div[2]/div/div/div[1]/a/h2"));
	    firstproduct.click();
	    //store the main window(parent window or handle)
	    
	    String mainwindow=driver.getWindowHandle();
	    System.out.println("main window"+mainwindow);
	    
	    //getWindowHandles()--->get all windowhandles
	    //it return set of string
	    
	    //SET--->collection of framework in java
	    //it represents a group of unique values but list allows duplication
	    
	    Set<String> allWindows=driver.getWindowHandles();
	   
	     //  List <String> WindowList=new ArrayList<>(allWindows);
	   // System.out.println("Total windows"+WindowList.size());
	   // String thirdchild=WindowList.get(3);
	    //0-->main   1--->1st child 2-->2nd child 3-->3rd child
	    //driver.switchTo().window(thirdchild);
	    
	    
	    //for (String win:WindowList)(
	  //  driver.switchTo().window(win);
	   // System.out.println(driver.getTitle();
	    
	    
	  
	    System.out.println("all window"+allWindows);
	    //switch to child window
	    //cntrl+space after for-->foreach
	    
for (String childwindow : allWindows) {
        	
        	//check if it is not the main window
        	
        	    if(!childwindow.equals(mainwindow))
        	    {
        	    	//important:need to switch to the child window
        	    	driver.switchTo().window(childwindow);
        	    	
        	    	
        	    	 WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        	    	
        	    	
        	    	WebElement product_title=wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("productTitle")));System.out.println("productTitle"+product_title.getText());
        	    	
        	    	       // driver.quit();
        	    	driver.close();
        	    }
}
	}
}
	
	


