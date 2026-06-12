package pack;

//Multinode Testing
	
	import java.net.URL;

	import org.openqa.selenium.WebDriver;

	import
	org.openqa.selenium.remote.DesiredCapabilities;
	import org.openqa.selenium.remote.RemoteWebDriver;
	import org.testng.annotations.Parameters;
	import org.testng.annotations.Test;

	public class Multinode_grid {

	@Parameters("browser")
	@Test
	public void runOnDifferentBrowsers(String
	browserName) throws Exception {

	DesiredCapabilities caps = new
	DesiredCapabilities();

	if
	(browserName.equalsIgnoreCase("chrome")) {
	caps.setBrowserName("chrome");
	} else if
	(browserName.equalsIgnoreCase("firefox")) {
	caps.setBrowserName("firefox");

	} else if
	(browserName.equalsIgnoreCase("edge")) {
	caps.setBrowserName("MicrosoftEdge");
	}

	WebDriver driver = new
	RemoteWebDriver(new URL("http://localhost:4444"),caps);
	driver.get("https://www.google.com");
	System.out.println(browserName + " Title: " + driver.getTitle());
	driver.quit();
	}

}
