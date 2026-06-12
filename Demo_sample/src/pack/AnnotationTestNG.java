package pack;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class AnnotationTestNG {
  @Test
  public void launchbrowser() {
	  WebDriver driver=new ChromeDriver();
		driver.get("https://demo.guru99.com/test/newtours");
		String title=driver.getTitle();
		System.out.println("title is"+title);
		
		String expected_title="Welcome: Mercury Tours";
				Assert.assertEquals(title,expected_title);
  }
}
