package datadrivenpack;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

//DDT EXCEL

public class DDIExcel {
	
	//we run the same test multiple times with different sets of input data
	//testing will automatically run this test 2 times-one for each row of data
	
	@Test(dataProvider="testdata")


	public void DemoProject(String username,String password) throws InterruptedException
	//row=iteration

	{  	

		//System.setProperty("webdriver.gecko.driver", "C:\\Users\\Faculty 1\\Desktop\\selenium\\geckodriver-v0.34.0-win64\\geckodriver.exe");
			
			WebDriver driver = new FirefoxDriver();
			
			//driver.get("http://demo.guru99.com/test/newtours/");
			driver.get("http://demo.guru99.com/test/newtours/");
		     driver.findElement(By.name("userName")).sendKeys(username);
		     driver.findElement(By.name("password")).sendKeys(password);
		     driver.findElement(By.name("submit")).click();
		     Thread.sleep(3000);
		        driver.quit();
		        
	}

	@DataProvider(name="testdata")

	public Object[][] TestDataFeed()
	//Dataprovider method usually returns a two dimensional object array
	//object[][]--->it can store any type of data(string,int,double etc...),parent class of all java classes
	//it is the standard format for dataprovider in testing ,it can support multiple sets of data


{
		//create object for next class
		ReadExcel config=new ReadExcel("C:\\testfolder_seleniumtest\\testdata.xlsx");
		
		int rows=config.getRowCount(0);


	Object[][] credentials=new Object[rows][2]; 
	//row always change so add for loop

	for(int i=0;i<rows;i++)
	{
		
		credentials[i][0]=config.getData(0,i,0);  
		//credentials[i][0]    
		credentials[i][1]=config.getData(0,i,1);    
		//credentials[i][1]     
	}

	return credentials;
	}

}



