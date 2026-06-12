package pack;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.ITestListener;
import org.testng.ITestResult;

import io.qameta.allure.Attachment;

public class TestListener implements ITestListener {
	
	public void onTestFailure(ITestResult result) {  //result hold the details
	//->test name,status,start and time,classname
		
	//access the same driver used in the testClass(logintestr)(driver variable is declared)
		//allows to capture a screenshot from the correct browser window
		
	Object testClass = result.getInstance();
		        WebDriver driver = ((LoginTest) testClass).driver;
		    
		        if (driver != null) {
		            saveScreenshot(driver);
		        }
		        
		        saveTextLog(result.getName()+"test failed and screenshot captured");
		    }

		    @Attachment(value = "Screenshot on Failure", type = "image/png")
		    public byte[] saveScreenshot(WebDriver driver) {
		        return ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES); 
		    }
		    
		    //attach text log to allure report
	// {0} means first argument of the message (method) as the name of the attachment


	@Attachment(value = "{0}", type = "text/plain")
		    public static String saveTextLog(String message) {
		        return message;
		    }

}
