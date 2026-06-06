package utilities;

import com.aventstack.extentreports.*;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

import java.io.File;

import org.apache.commons.io.FileUtils;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class ExtentReportListener implements ITestListener {

    private static ExtentReports extent;
    private static ExtentTest test;

    @Override
    public void onStart(ITestContext context) {
    	try {
          String reportDir = "test-output/reports";
          FileUtils.forceMkdir(new File(reportDir));
      } catch (Exception e) {
          e.printStackTrace();
      }

      ExtentSparkReporter sparkReporter = new ExtentSparkReporter(
              System.getProperty("user.dir") + "/test-output/reports/extent.html");
      extent = new ExtentReports();
      extent.attachReporter(sparkReporter);

      extent.setSystemInfo("Tester", "Tushar");
      extent.setSystemInfo("Environment", "QA");
    }
   
    @Override
    public void onTestStart(ITestResult result) {
        test = extent.createTest(result.getMethod().getMethodName());
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        test.pass("Test passed: " + result.getMethod().getMethodName());
    }

    @Override
    public void onTestFailure(ITestResult result) {
        test.fail("Test failed: " + result.getMethod().getMethodName());
        test.fail(result.getThrowable());
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        test.skip("Test skipped: " + result.getMethod().getMethodName());
    }

    @Override
    public void onFinish(ITestContext context) {
        extent.flush();
    }
    public static ExtentTest getTest() {
    	
    	System.out.println("Test name is "+test);
        return test;
    }
}

