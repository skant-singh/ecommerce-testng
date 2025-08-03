package sites.ecommerce.testComponents;

import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import sites.ecommerce.resources.TestReport;

public class TestListener extends BaseTest implements ITestListener{
	ExtentReports extent;
	ExtentTest test;
	ThreadLocal<ExtentTest> thread=new ThreadLocal<>();
	
	
	public void onTestStart(ITestResult result) {
		
	test=extent.createTest(result.getMethod().getMethodName());
	thread.set(test);
	}
	
	public void onTestSuccess(ITestResult result) {
		thread.get().log(Status.PASS,"Test1 passed");
	}
	
	public void onTestFailure(ITestResult result) {
		
		thread.get().fail(result.getThrowable());
		
		try {
			 driver=(WebDriver)result.getTestClass().getRealClass().getField("driver").get(result.getInstance());
			
			String screenshotPath=takeScreenShot(result.getMethod().getMethodName(),driver);
			thread.get().addScreenCaptureFromPath(screenshotPath);
			
		} catch (Exception e) {
			e.printStackTrace();
		} 
	}
	
	public void onTestSkipped(ITestResult result) {
		
	}
	
	public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
	}
	
	public void onTestFailedWithTimeout(ITestResult result) {
		
	}
	
	public void onStart(ITestContext context) {
		System.out.println("onStart");
		extent=TestReport.getReportObject();
	}
	
	public void onFinish(ITestContext context) {
		extent.flush();
	}
}
