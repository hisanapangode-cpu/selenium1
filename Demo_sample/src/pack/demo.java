package pack;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class demo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

			System.setProperty("webriver.chrome.driver","C:\\Users\\shahe\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
			//chromedriver path copy
					 
			WebDriver driver=new ChromeDriver();
			
			
			//to navigate to a webpage
			driver.get("https://www.amazon.in");

	}

}
