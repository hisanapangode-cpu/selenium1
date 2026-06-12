package webdriver_listener_pack;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.events.EventFiringDecorator;

public class Webdriverlistener {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
WebDriver originalDriver = new ChromeDriver();
        
        //create listener object
        EventCapture_Listener listener=new EventCapture_Listener();
        

        // Decorate the driver with the listener  //attach the listener using EventFiringDecorator
        WebDriver driver = new EventFiringDecorator(listener).decorate(originalDriver);
        
        //
        // Use the decorated driver for testing
        driver.get("https://www.google.com");
        
        WebElement searchBox = driver.findElement(By.name("q"));
        searchBox.sendKeys("Selenium WebDriver");
        searchBox.submit();

        // Close the browser
        //driver.quit();
    }

	}


