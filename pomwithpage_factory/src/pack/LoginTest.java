package pack;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class LoginTest {
	
	WebDriver driver;
	LoginPage loginpage;
	@BeforeClass
	public void setUp()
	{
		
	       driver=new FirefoxDriver();
	     driver.get("http://demo.guru99.com/test/newtours");
	     
	     //initialise pageobject
	     loginpage=new LoginPage(driver);  
	     
	}
	@Test
	public void testLogin(){
		//use page object method to perform actions
		loginpage.enterUsername("mercury");
		loginpage.enterPassword("mercury");
		loginpage.clickLoginButton();
	}
	
	@AfterClass
	public void teardown()
	{
		driver.quit();
	}

}
