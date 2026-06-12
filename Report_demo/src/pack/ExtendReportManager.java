package pack;

import java.io.File;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentHtmlReporter;

//GET DIRECTORY OR WORKSPACE

public class ExtendReportManager {
	static ExtentReports extent;
	private static ExtentHtmlReporter htmlReporter;
	private static ExtentTest test;
	// Initialize the Extent Report
	public static ExtentReports getReportInstance() {


	if (extent == null) {
	String reportPath = System.getProperty("user.dir") + "/reports/";
	File reportDir = new File(reportPath);
	if (!reportDir.exists()) {
	reportDir.mkdirs(); // Create directory if it does not exist
	
	}
	//START REPORTERS
	ExtentHtmlReporter reporter = new ExtentHtmlReporter(reportPath + "ExtentReport.html");
	extent = new ExtentReports();
	//THIS WILL CREATE EXTENDREPORT.html IN PROJECT DIRECTORY
	
	//CREATE EXTENDREPORTS AND ATTACH REPORTER

	extent.attachReporter(reporter);
	}
	return extent;
	}
	}



