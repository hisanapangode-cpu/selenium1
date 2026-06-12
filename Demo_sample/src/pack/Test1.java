package pack;

import org.junit.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Test1 {
	
	@Test
	
	public void launchbrowser() {
		WebDriver driver=new ChromeDriver();
		driver.get("https://demo.guru99.com/test/newtours");
		String title=driver.getTitle();
		System.out.println("title is"+title);
	}
	
	

}
