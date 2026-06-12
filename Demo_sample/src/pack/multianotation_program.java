package pack;

import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class multianotation_program {
 
   
	  
	  @BeforeTest
	  public void setUP() {
		  System.out.println("browser launched");
	 }
	  @Test
	  public void logintest() {
		  System.out.println("login successfull");
	  }
	  
	  @AfterTest
	  public void closebrowser() {
		  System.out.println("browser closed"); 
	  }
  }

