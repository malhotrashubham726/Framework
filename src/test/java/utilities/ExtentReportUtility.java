package utilities;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

import org.apache.logging.log4j.core.config.plugins.convert.Base64Converter;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import testBase.BaseClass;

public class ExtentReportUtility implements ITestListener {
	public ExtentSparkReporter sparkReporter;
	public ExtentReports extentReports;
	public ExtentTest test;
	public String repName;
	
	public void onStart(ITestContext context) {
//		SimpleDateFormat df=new SimpleDateFormat("yyyy.MM.dd.HH.mm.ss");
//		Date dt=new Date();
//		String currentdateTimestamp=df.format(dt);
		
		String timestamp=new SimpleDateFormat("yyyy.MM.dd.HH.mm.ss").format(new Date());
		repName="Test-Report-" + timestamp + ".html";
		
		File f=new File(System.getProperty("user.dir") + "\\reports\\" + repName);
		sparkReporter=new ExtentSparkReporter(f);
		sparkReporter.config().setDocumentTitle("Opencart Automation Report");
		sparkReporter.config().setReportName("OpenCart Functional testing");
		sparkReporter.config().setTheme(Theme.DARK);
		
		extentReports=new ExtentReports();
		extentReports.attachReporter(sparkReporter);
	
		extentReports.setSystemInfo("Application", "opencart");
		extentReports.setSystemInfo("Module", "admin");
		extentReports.setSystemInfo("Computer Name", "localhost");
		extentReports.setSystemInfo("Environment", "QA");	
		extentReports.setSystemInfo("User Name", System.getProperty("user.name"));
		
		String os=context.getCurrentXmlTest().getParameter("os");
		extentReports.setSystemInfo("Operating system", os);
		
		String browser=context.getCurrentXmlTest().getParameter("browser");
		extentReports.setSystemInfo("Browser name", browser);
		
		List<String> includedGroups=context.getCurrentXmlTest().getIncludedGroups();
		if(!includedGroups.isEmpty()) {
			extentReports.setSystemInfo("Groups", includedGroups.toString());
		}
		
	}
	
	public void onTestSuccess(ITestResult result) {
		test=extentReports.createTest(result.getTestClass().getName());
		test.assignCategory(result.getMethod().getGroups());
		test.log(Status.PASS, result.getName() + " got successfully executed");
	}
	
	public void onTestSkipped(ITestResult result) {
		test=extentReports.createTest(result.getTestClass().getName());
		test.assignCategory(result.getMethod().getGroups());
		test.log(Status.SKIP, result.getName() + " got skipped");
		test.log(Status.INFO, result.getThrowable().getMessage());
	}

	public void onTestFailure(ITestResult result) {
		test=extentReports.createTest(result.getTestClass().getName());
		test.assignCategory(result.getMethod().getGroups());
		
		test.log(Status.FAIL, result.getName() + " got failed");
		test.log(Status.INFO, result.getThrowable().getMessage());
		
		try {
			String imgPath=new BaseClass().captureScreen(result.getName());
			test.addScreenCaptureFromPath(imgPath);
		}
		
		catch(IOException e) {
			e.printStackTrace();
		}
	}

	public void onFinish(ITestContext context) {
		extentReports.flush();
	}
	
}
