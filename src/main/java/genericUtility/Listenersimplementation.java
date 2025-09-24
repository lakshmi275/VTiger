package genericUtility;

import java.io.IOException;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.Reporter;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class Listenersimplementation implements ITestListener {
	
	JavaUtility jUtil=new JavaUtility();
	String dateTimeStamp=jUtil.getCalendarDetails("dd-MM-YYYY hh-mm-ss");
	ExtentReports reports;
	ExtentTest test;

	@Override
	public void onTestStart(ITestResult result) {
		String metodName=result.getMethod().getMethodName();
		System.out.println(metodName + "Test method started");
		Reporter.log(metodName + "Test method started");
		//Creating fields in the extent reports for every test method getting executed
		test=reports.createTest(metodName);
		
		
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		//Fetching method name of the test method during runtime
		String metodName=result.getMethod().getMethodName();
		//The below line will get printed in the console output window
		System.out.println(metodName + " Test method executed successfully");
		Reporter.log(metodName + " Test method executed successfully");
		//logging the status as PASS in the extent reports for the test method getting executed successfully
		test.log(Status.PASS, metodName+" --executed successfully");
	}

	@Override
	public void onTestFailure(ITestResult result) {
		
		String metodName=result.getMethod().getMethodName();
		System.out.println(metodName + " Test method failed");
		Reporter.log(metodName + " Test method failed");
		//logging the status as FAIL in the extent reports for the test method getting failed
		test.log(Status.FAIL, metodName+" --failed");
		//logging the information i,e the throwable message in the extent reports for the failed test method
		test.log(Status.INFO, result.getThrowable());
		//creating screenshot name with method name and date time stamp to make the name unique everytime
		JavaUtility jUtil= new JavaUtility();
		String dateTimeStamp=jUtil.getCalendarDetails("dd-MM-YYYY hh-mm-ss");
		String screenshotName=metodName+"--"+dateTimeStamp;
		SeleniumUtility sUtil= new SeleniumUtility();
		try {
			//capturing the screenshot of the webpage for a failed test method
			String path=sUtil.takeScreenShotOfWebPage(BaseClass.sDriver, screenshotName);
			test.addScreenCaptureFromPath(path);
			//attaching screenshot to the failed test in Extent Report by passing the absolute path of ss
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	@Override
	public void onTestSkipped(ITestResult result) {
		String metodName=result.getMethod().getMethodName();
		System.out.println(metodName + "Test method skipped");
		Reporter.log(metodName + "Test method skipped");
		//logging the status as SKIP in the extent reports for the test method getting SKIPPED
		test.log(Status.SKIP, metodName+" --skipped");
		
	}

	@Override
	public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
		
	}

	@Override
	public void onTestFailedWithTimeout(ITestResult result) {
		
	}

	@Override
	public void onStart(ITestContext context) {
		System.out.println("suite execution started");
		//configuring the extent report i,e., setting name,path, and other configurations
		ExtentSparkReporter reporter=new ExtentSparkReporter(".\\Extent Reports\\report"+dateTimeStamp+".html");
		reporter.config().setDocumentTitle("VTiger Execution reports");
		reporter.config().setReportName("VTiger Report");
		reporter.config().setTheme(Theme.DARK);
		
		//generating any empty Extent report with all the configuration done using ExtentSparkReporter
		reports=new ExtentReports();
		reports.attachReporter(reporter);
		reports.setSystemInfo("Base URL", "http//localhost:8888");
		reports.setSystemInfo("Base platform", "Windows");
		reports.setSystemInfo("Base browser", "chrome");
		reports.setSystemInfo("Base engineer", "Lakshmi");
	}

	@Override
	public void onFinish(ITestContext context) {
		System.out.println("suite execution finished");
		reports.flush();
		
	}
	

}
