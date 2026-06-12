package Pack;

import org.testng.annotations.Test;

public class logintest_demo {
 
	  @Test
	  	public void logintest() {
	  		System.out.println("login succesfull");
	  	}
	  	
	  	@Test(dependsOnMethods="logintest")  //it will run only LoginTestDemo is successfull
	  	public void Dashboard_method() {
	  		System.out.println("dashboard verified");
	  	}
  }

