package utilities;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import testCases.BaseClass;

import java.awt.*;
import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

public class ExtentReporting implements ITestListener {

    public ExtentSparkReporter sparkReporter;
    public ExtentReports extent;
    public ExtentTest test;
    String reportName;

    public void onStart(ITestContext context) {

        SimpleDateFormat df = new SimpleDateFormat("yyyy.MM.dd.HH.mm.ss");
        Date dt = new Date();
        String currentdatetimestamp = df.format(dt);

        reportName = "Test-Report-"+currentdatetimestamp+".html";

        sparkReporter = new ExtentSparkReporter(".\\Reports\\"+reportName);
        sparkReporter.config().setDocumentTitle("Opencart Automation Report");
        sparkReporter.config().setReportName("opencart Functional Testing");
        sparkReporter.config().setTheme(Theme.DARK);

        extent = new ExtentReports();
        extent.attachReporter(sparkReporter);
        extent.setSystemInfo("Application","opencart");
        extent.setSystemInfo("Module","Admin");
        extent.setSystemInfo("Sub Module","Customers");
        extent.setSystemInfo("Username",System.getProperty("user.name"));
        extent.setSystemInfo("Environment","QA");
        String OS =  context.getCurrentXmlTest().getParameter("os");
        String Browser =  context.getCurrentXmlTest().getParameter("browser");
        List<String> Groups = context.getCurrentXmlTest().getIncludedGroups();
        if(!Groups.isEmpty()){
            extent.setSystemInfo("groups",Groups.toString());
        }
        extent.setSystemInfo("OS",OS);
        extent.setSystemInfo("Browser",Browser);
    }


    public void onTestSuccess(ITestResult result) {
       test =  extent.createTest(result.getTestClass().getName());
       test.assignCategory(result.getMethod().getGroups());
       test.log(Status.PASS,result.getName()+" got successfully executed");
    }

    public void onTestFailure(ITestResult result) {
        test = extent.createTest(result.getTestClass().getName());
        test.assignCategory(result.getMethod().getGroups());
        test.log(Status.FAIL,result.getName()+"got failed");
        test.log(Status.INFO, result.getThrowable().getMessage());
        try {
            String path = new BaseClass().takescreenshot(result.getName());
            test.addScreenCaptureFromPath(path);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void onTestSkipped(ITestResult result) {
        test = extent.createTest(result.getTestClass().getName());
        test.assignCategory(result.getMethod().getGroups());
        test.log(Status.SKIP,result.getName()+"got skipped");
        test.log(Status.INFO,result.getThrowable().getMessage());
    }

    public void onFinish(ITestContext context) {
        extent.flush();
        //open report automatically
        String loc = System.getProperty("user.dir")+"\\Reports\\"+reportName;
        File f = new File(loc);
        try{
            Desktop.getDesktop().browse(f.toURI());
        } catch (IOException e) {
            e.printStackTrace();
        }

    }




}
