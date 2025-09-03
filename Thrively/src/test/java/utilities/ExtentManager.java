   package utilities;

import java.awt.Desktop;
import java.io.File;
import java.io.IOException;
import java.lang.System.Logger;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import test_base.Common_Class;

public class ExtentManager implements ITestListener  {

    public ExtentSparkReporter sparkReporter;
    public ExtentReports extent;
    public ExtentTest test;

    String repName;
    

    public void onStart(ITestContext testContext) {
        String timeStamp = new SimpleDateFormat("yyyy.MM.dd.HH.mm.ss").format(new Date());
        repName = "Myautomation" + timeStamp + ".html";

        String reportPath = System.getProperty("user.dir") + File.separator + "Reports" + File.separator + repName;

        sparkReporter = new ExtentSparkReporter(reportPath);
        sparkReporter.config().setDocumentTitle("Thrively Automation Report");
        sparkReporter.config().setReportName("Thrively Functional Testing");
        sparkReporter.config().setTheme(Theme.DARK);

        extent = new ExtentReports();
        extent.attachReporter(sparkReporter);

        extent.setSystemInfo("Application", "Thrively");
        extent.setSystemInfo("Module", "Educator");
        extent.setSystemInfo("Sub Module", "Registration");
        extent.setSystemInfo("User Name", System.getProperty("user.name"));
        extent.setSystemInfo("Environment", "QA");
    }

   
    public void onTestSuccess(ITestResult result) {
        test = extent.createTest(result.getTestClass().getName());
      //  test.assignCategory(result.getMethod().getGroups());
        test.log(Status.PASS, result.getName() + " got successfully executed");

       // testResults.put(result.getName(), "PASS"); // ✅ Store result
    }


    public void onTestFailure(ITestResult result) {
        test = extent.createTest(result.getTestClass().getName());
       // test.assignCategory(result.getMethod().getGroups());
        test.log(Status.FAIL, result.getName() + " got failed");
        test.log(Status.INFO, result.getThrowable().getMessage());
        

       // testResults.put(result.getName(), "FAIL"); // ✅ Store result
try {
        String imgPath = new Common_Class().captureScreen(result.getName());
		test.addScreenCaptureFromPath(imgPath);
	 }catch(IOException e1)
{
		 e1.printStackTrace();
}
    }
   
    public void onTestSkipped(ITestResult result) {
        test = extent.createTest(result.getTestClass().getName());
       // test.assignCategory(result.getMethod().getGroups());
        test.log(Status.SKIP, result.getName() + " got skipped");
        test.log(Status.INFO, result.getThrowable().getMessage());

       // testResults.put(result.getName(), "SKIPPED"); // ✅ Store result
    }

   
    public void onFinish(ITestContext testContext) {
        extent.flush();
        String pathOfExtentReport = System.getProperty("user.dir") + File.separator + "Reports" + File.separator + repName;
        File extentReport = new File(pathOfExtentReport);
        try {
            Desktop.getDesktop().browse(extentReport.toURI());
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
