package ListenersDemo;

import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class ExtentReportManager implements ITestListener {
	public ExtentSparkReporter sparkReporter; //UI of the report
	public ExtentReports extent; //populate comment info on the report
	public ExtentTest test; //create test case entries in the report and update status of the test methods
	public void onStart(ITestContext context)
{
		String timestamp = new SimpleDateFormat("yyyy.MM.dd.HH.mm.ss").format(new Date());
		String basePath = System.getProperty("user.dir");
		new File(basePath + "/ExtentOutput").mkdirs();
		ExtentSparkReporter sparkReporter = new ExtentSparkReporter(basePath + "/ExtentOutput/Report_" + timestamp + ".html");
				System.out.println("onStart triggered");

		System.out.println("Saving report to: " + sparkReporter.getFile().getPath());

		System.out.println("Project Directory: " + System.getProperty("user.dir"));
	//sparkReporter=new ExtentSparkReporter("N:\\Eclipse\\SeleniumLearn\\ExtentOutput\\rept.html");
		sparkReporter.config().setDocumentTitle("Automation Report");
	sparkReporter.config().setReportName("Functional Testing");
	sparkReporter.config().setTheme(Theme.DARK);
	extent=new ExtentReports();
	extent.attachReporter(sparkReporter);
	extent.setSystemInfo("Computer Name", "Environment");
	extent.setSystemInfo("Enviroment", "QA");
	extent.setSystemInfo("Tester","Pavan");
	extent.setSystemInfo("OS", "Windows10");
	extent.setSystemInfo("Browser Name", "Chrome");
}
	public void onTestSucess(ITestResult result)
	{
		test = extent.createTest(result.getName()); // create new entry in the report
		test.log(Status.PASS, "Test Case is Passed: "+result.getName()); //update status P/F/S
		}
	public void onTestFailure(ITestResult result)
	{
		test = extent.createTest(result.getName());
		test.log(Status.FAIL, "Test case is Failed: "+result.getName());
		test.log(Status.FAIL, "Test case is Failed: "+result.getThrowable());
		
}
	
	public void onTestSkipped(ITestResult result)
	{
		test=extent.createTest(result.getName());
		test.log(Status.SKIP, "Test case is Skipped: "+result.getThrowable());
				
}
	/*public void onTestFinish(ITestResult result)
	{
		extent.flush();
	}
	*/
}

