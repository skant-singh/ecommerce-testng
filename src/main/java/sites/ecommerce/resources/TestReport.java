package sites.ecommerce.resources;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class TestReport {
	
	public static ExtentReports getReportObject() {
		
		ExtentSparkReporter reporter=new ExtentSparkReporter(System.getProperty("user.dir")+"//reports//index.html");
		reporter.config().setDocumentTitle("Automation Test Report");
		reporter.config().setReportName("Daily Regression Report");
		
		ExtentReports extentReports=new ExtentReports();
		extentReports.attachReporter(reporter);
		extentReports.setSystemInfo("Tester", "Shashikant Singh");
		
		return extentReports;
	}

}
