package pack;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {
	
WebDriver driver;
	
	private By Emailid=By.xpath("//input[contains(@id,'email')]");
	private By Password=By.xpath("//input[contains(@name,'password')]");
	private By loginbutton=By.xpath("//html/body/div[1]/div/div[1]/div/div/div/div[3]/div/div/div[3]/div[1]/form/div[7]/button");
	
	public void typeEmail(String Email)
	{
		driver.findElement(Emailid).sendKeys(Email);
	}
	
	public void typePassword(String pwd)
	{
		driver.findElement(Password).sendKeys(pwd);
	}

	
	public void clickcontinue()
	{
		driver.findElement(loginbutton).click();
		
	}

	public LoginPage(WebDriver driver) {
		this.driver=driver;
		
	}
}

//*[@id="mweb-unauth-container"]/div/div[3]/div/div/div[3]/div[1]/form/div[7]/button/div
