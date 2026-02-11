package com.utilities;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class MyExtentReport {
	public static void main(String[] args) {
		ExtentSparkReporter sparkReporter = new ExtentSparkReporter("C:\\Users\\HP\\eclipse-workspace\\Advanced_Selenium\\TestCaseReports\\MyReports.html");
		sparkReporter.config().setDocumentTitle("Aoutomation Reports");
		sparkReporter.config().setReportName("Regression Test Report");
		sparkReporter.config().setTheme(Theme.DARK);
		
		ExtentReports reports = new ExtentReports();
		reports.setSystemInfo("Tester Name", "Amrit");
		reports.setSystemInfo("Environment", "QA");
		reports.setSystemInfo("OS", "Window");
		reports.setSystemInfo("Browser", "Chrome");
		
		reports.attachReporter(sparkReporter);
		
		ExtentTest test= reports.createTest("TestCase");
		test.log(Status.PASS, "Test Case Pass");
		test.log(Status.FAIL, "Test Case Fail");
		test.log(Status.SKIP, "Test Case Skip");
		
		reports.flush();
		
		
	}

}
