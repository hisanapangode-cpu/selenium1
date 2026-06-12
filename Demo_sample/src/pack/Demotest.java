package pack;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class Demotest {
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.setProperty("webdriver.gecko.driver", "C:\\Users\\shahe\\Downloads\\geckodriver-v0.34.0-win64\\geckodriver.exe");
		WebDriver driver=new FirefoxDriver();
		
		
		//to navigate to a webpage
		driver.get("https://www.amazon.in");

	}

}
