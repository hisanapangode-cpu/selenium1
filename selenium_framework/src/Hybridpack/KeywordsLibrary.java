package Hybridpack;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class KeywordsLibrary {
	WebDriver driver;

    public void openBrowser(String browser) {
        if (browser.equalsIgnoreCase("chrome")) {
            driver = new ChromeDriver();
            driver.manage().window().maximize();
        }
    }

    public void navigate(String url) {
        driver.get(url);
    }

    public void enterText(String locatorType, String locatorValue, String data) {
    	//in excel text will be executed
        if (locatorType.equalsIgnoreCase("id")) {
            driver.findElement(By.id(locatorValue)).sendKeys(data);
        } else if (locatorType.equalsIgnoreCase("name")) {
            driver.findElement(By.name(locatorValue)).sendKeys(data);
        }
    }

    public void click(String locatorType, String locatorValue) {
        if (locatorType.equalsIgnoreCase("id")) {
            driver.findElement(By.id(locatorValue)).click();
        } else if (locatorType.equalsIgnoreCase("name")) {
            driver.findElement(By.name(locatorValue)).click();
        }
    }

    public void closeBrowser() {
        driver.quit();
    }
}


