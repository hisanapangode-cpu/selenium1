package pack;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

//project -->rightclick-->properties---> click resource--->expand--->get location

public class SampleTest {
	WebDriver driver;
	ExtentReports extent;
	ExtentTest test;
	@BeforeSuite
	public void setupExtent() {
	extent = ExtendReportManager.getReportInstance();
	}
	@BeforeTest
	public void setup() {

	//System.setProperty(&quot;webdriver.gecko.driver&quot;,&quot;D:\\selenium\\geckodriver-v0.29.1-win64\\geckodriver.exe&quot;);
	driver=new FirefoxDriver();
	//driver = new ChromeDriver();

	driver.manage().window().maximize();
	}
	@Test
	public void testGoogleSearch() {
		//CREATE A TOGGLE FOR THE GIVEN TEST,ADDS,ALL LOG EVENTS UNDER IT
		//CREATEST--->WE CAN MENTION THE TESTNAME HERE
	test = extent.createTest("Google Search Test");
	test.log(Status.INFO, "starting test case");
	
	driver.get("https://www.google.com");
	
	if (driver.getTitle().contains("Google")) {
	test.pass("Navigated to Google successfully");
	} else {
	test.fail("Failed to navigate to Google");
	}
	}
	@AfterTest
	public void tearDown() {
	// driver.quit();
	extent.flush();
	}
	@AfterSuite
	public void closeReport() {
	// extent.flush();
	//ExtentReportManager.getReportInstance().flush();
	}

}
