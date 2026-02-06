package testBase;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import org.testng.ITestContext;
import org.testng.ITestResult;
import org.testng.TestListenerAdapter;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
public class MyListener extends TestListenerAdapter {
    ExtentSparkReporter sparkReporter;
    ExtentReports extent;
    ExtentTest test;

    @Override
    public void onStart(ITestContext con) {   
        System.out.println("Test Suite Started: " );
        String path = System.getProperty("user.dir");
        System.out.println("Path is: " + path);
        LocalDateTime now = LocalDateTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyMMdd_HHmmss");
        String formattedDateTime = now.format(formatter);
        sparkReporter = new ExtentSparkReporter("C:\\project\\open\\src\\Reports/MyReport_" + formattedDateTime + ".html");
        sparkReporter.config().setDocumentTitle("Automation Test Report");
        sparkReporter.config().setReportName("Functional Test Report"); 
        sparkReporter.config().setTheme(Theme.STANDARD);
        
        extent = new ExtentReports();
        extent.attachReporter(sparkReporter);
        
        extent.setSystemInfo("Host name", "LocalHost");
        extent.setSystemInfo("Environment", "QA");
        extent.setSystemInfo("Tester-Name", "Ravikiran");
        extent.setSystemInfo("Browser", con.getCurrentXmlTest().getParameter("browser"));
        extent.setSystemInfo("OS", "Windows 10"); 
        extent.setSystemInfo("Application", "open cart");


    }
    

    @Override
    public void onTestSuccess(ITestResult result) {
        System.out.println("Test Passed");
        test =extent.createTest(result.getName());
        test.log(Status.PASS, "Test CASE Passed: "+result.getTestClass().getName());
        // try{
        //     String screenPath = ((BasicSetup)result.getInstance()).CaptureScreen(result.getName());
        //     test.addScreenCaptureFromPath(screenPath);
        // }catch(Exception e){
        //     e.printStackTrace();
        // }
    }

    @Override
    public void onTestFailure(ITestResult result) {
        System.out.println("Test Failed: ");
        test = extent.createTest(result.getTestClass().getName());
        test.log(Status.FAIL, "Test CASE Failed: "+ result.getThrowable());
        
        
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        System.out.println("Test Skipped: ");
        test = extent.createTest(result.getName());
        test.log(Status.SKIP, "Test CASE Skipped: "+result.getName());
    }
    
    @Override
    public void onFinish(ITestContext con) {
        System.out.println("Test Suite Finished: " );
        extent.flush();
        System.out.println("Report generated successfully.");
    }
}
