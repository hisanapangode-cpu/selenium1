package pack;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
	


		
		WebDriver driver;
		
		
		public LoginPage(WebDriver driver)   //constructor invoke from LoginTest.java
		{
			this.driver=driver;
			PageFactory.initElements(driver, this);
		}
			
		//define elements using @FindBy annotation
		//no need to give findelementbyid everytime and store it in a webelement
		//WebElement usernamefield initialize usernamefield with this locator name="username"
		//WebElement passwordfield intitialize passwordfield with name="password"
		
		//@FindBy Annotation provided by page factory
		
			@FindBy(name="userName")
			WebElement usernameField;

			@FindBy(name="password")
			WebElement passwordfield;

			@FindBy(name="submit")
			WebElement submitbutton;
			//actions on elements

			public void enterUsername(String username){
				usernameField.sendKeys(username);
			}

			public void enterPassword(String password){
				passwordfield.sendKeys(password);
			}


			public void clickLoginButton(){
				submitbutton.click();
			
			
			
		}

}
