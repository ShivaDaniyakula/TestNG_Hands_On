package ListenersDemo;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.annotations.Test;

public class MyListener implements ITestListener {
  @Test
   public void onStart(ITestContext context) {
	   System.out.println("start execute");
	  }
 public void onTestStart(ITestResult result) {
	   System.out.println("Test start");
	  }
  public void onTestSuccess(ITestResult result) {
	   System.out.println("Test Pass");
	  }
  public void onTestFailure(ITestResult result) {
	    System.out.println("Test Fail");
	  }
  public void onTestSkipped(ITestResult result) {
	    System.out.println("Test Skip");
	  }
}
