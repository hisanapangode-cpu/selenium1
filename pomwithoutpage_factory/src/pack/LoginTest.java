package pack;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class LoginTest {
	
	WebDriver driver;
	   WebDriverWait wait;
	   LoginPage loginpage;

	@BeforeTest
	public void SetDriver()
	{
		
		 String path=System.getProperty("user.dir");//current workspace location
		// System.setProperty("webdriver.chrome.driver","D:\\selenium\\chromedriver-win64 (4)\\chromedriver-win64\\chromedriver.exe" );
		
	    driver=new ChromeDriver();
	    loginpage=new LoginPage(driver);
	  
		 driver.get("https://www.pinterest.com/login/");
		
	}

	  @Test
	     public void verifyLogin() throws InterruptedException {
		   
		   loginpage.typeEmail("shabanams113@gmail.com");
		   loginpage.typePassword("Inara@2024");
		 	    loginpage.clickcontinue();
		    
		
	}

}
