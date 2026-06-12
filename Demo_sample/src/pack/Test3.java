package pack;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Test3 {
	
	@Test
	
	public void launchbrowser() {
		WebDriver driver=new ChromeDriver();
		driver.get("https://demo.guru99.com/test/newtours");         //LOGINPAGE
	     
}
}
