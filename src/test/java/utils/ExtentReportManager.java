package utils;

import java.awt.Desktop;
import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import base.BaseTest;

public class ExtentReportManager implements ITestListener {
	

	    private ExtentSparkReporter sparkReporter;
	    private ExtentReports extent;
	    private ExtentTest test;

	    private String reportName;

	    // ----------- ON START -----------
	    @Override
	    public void onStart(ITestContext context) {
	        String timestamp = new SimpleDateFormat("yyyy.MM.dd.HH.mm.ss").format(new Date());
	        reportName = "Test-Report-" + timestamp + ".html";

	        // Create Spark Reporter
	        sparkReporter = new ExtentSparkReporter(System.getProperty("user.dir") + "/reports/" + reportName);
	        sparkReporter.config().setDocumentTitle("General Store Automation");
	        sparkReporter.config().setReportName("Appium Functional Test Report");
	        sparkReporter.config().setTheme(Theme.DARK);

	        // Create ExtentReports object
	        extent = new ExtentReports();
	        extent.attachReporter(sparkReporter);

	        // System Info
	        extent.setSystemInfo("Application", "General Store");
	        extent.setSystemInfo("Module", "Mobile Automation");
	        extent.setSystemInfo("Tester", System.getProperty("user.name"));
	        extent.setSystemInfo("Environment", "QA");

	        // Optional: OS / Device / Groups
	        String os = context.getCurrentXmlTest().getParameter("os");
	        if (os != null) extent.setSystemInfo("OS", os);

	        String device = context.getCurrentXmlTest().getParameter("device");
	        if (device != null) extent.setSystemInfo("Device", device);

	        List<String> groups = context.getCurrentXmlTest().getIncludedGroups();
	        if (!groups.isEmpty()) extent.setSystemInfo("Groups", groups.toString());
	    }

	    // ----------- ON TEST SUCCESS -----------
	    @Override
	    public void onTestSuccess(ITestResult result) {
	        test = extent.createTest(result.getMethod().getMethodName());
	        test.assignCategory(result.getMethod().getGroups());
	        test.log(Status.PASS, result.getName() + " - PASSED");
	    }

	    // ----------- ON TEST FAILURE -----------
	    @Override
	    public void onTestFailure(ITestResult result) {
	        test = extent.createTest(result.getMethod().getMethodName());
	        test.assignCategory(result.getMethod().getGroups());
	        test.log(Status.FAIL, result.getName() + " - FAILED");
	        test.log(Status.INFO, result.getThrowable());

	        try {
	            // Capture screenshot from BaseTest
	            BaseTest base = (BaseTest) result.getInstance();
	            String screenshotPath = base.captureScreen(result.getMethod().getMethodName(),base.getDriver());
	            test.addScreenCaptureFromPath(screenshotPath);
	        } catch (IOException e) {
	            e.printStackTrace();
	        }
	    }

	    // ----------- ON TEST SKIPPED -----------
	    @Override
	    public void onTestSkipped(ITestResult result) {
	        test = extent.createTest(result.getMethod().getMethodName());
	        test.assignCategory(result.getMethod().getGroups());
	        test.log(Status.SKIP, result.getName() + " - SKIPPED");
	        test.log(Status.INFO, result.getThrowable());
	    }

	    // ----------- ON FINISH -----------
	    @Override
	    public void onFinish(ITestContext context) {
	        extent.flush();

	        // Auto-open report in browser
	        try {
	            String path = System.getProperty("user.dir") + "/reports/" + reportName;
	            File reportFile = new File(path);
	            if (reportFile.exists()) {
	                Desktop.getDesktop().browse(reportFile.toURI());
	            }
	        } catch (IOException e) {
	            e.printStackTrace();
	        }
	    }



}
