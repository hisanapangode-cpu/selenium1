package webdriver_listener_pack;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.events.WebDriverListener;
import org.testng.annotations.Test;

public class EventCapture_Listener implements WebDriverListener {

@Override
	public void afterClick(WebElement element) {
		// TODO Auto-generated method ;stub
		System.out.println("clicked on"+element);

}
	
	@Override
	public void beforeClick(WebElement element) {
		// TODO Auto-generated method ;stub
		System.out.println("Before clicking on"+element);

}
	

	@Override
	public void beforeGet(WebDriver driver,String url) {
		// TODO Auto-generated method ;stub
		System.out.println("Navigating to "+url);

}
	

	@Override
	public void afterGet(WebDriver driver,String url) {
		// TODO Auto-generated method ;stub
		System.out.println("Navigated  to "+url);

} {
  }
}
