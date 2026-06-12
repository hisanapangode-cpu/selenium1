package pack;

//XPATH AXES METHOD

import org.testng.annotations.Test;

 

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
//import org.testng.annotations.Test;

public class xpath {
  @Test
  public void f() {
	  //parent child example
	  WebDriver driver=new FirefoxDriver();
	  driver.get("https://the-internet.herokuapp.com/checkboxes");
	  driver.findElement(By.xpath("//h3[text()='Checkboxes']//parent::div")).click();
	  driver.findElement(By.xpath("//form[@id='checkboxes']//child::input[2]")).click();
	  
	  //ancestor div
	  driver.findElement(By.xpath("//form[@id='checkboxes']//ancestor::div[2]")).click();
			  }
}
//search the xpath in the inspected section by using cntrl+x


 ////form[@id='checkboxes']//ancestor::div[2]
////form[@id='checkboxes']//following::input[2]



