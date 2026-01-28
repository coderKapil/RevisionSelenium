package utilities;

import java.awt.Desktop;
import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import testBase.BaseClass;

public class ExtentReport  implements ITestListener  {

	public ExtentSparkReporter sparkReporter; //UI of the report
	public ExtentReports extent; //populate common information in the report
	public ExtentTest test; //creating test case entries in the report and updates status of the test methods 
	
	String repName;
	
	public void onStart(ITestContext testContext) {
	/*   SimpleDateFormat df = new SimpleDateFormat("yyyy.MM.dd.HH.mm.ss");
	   Date dt = new Date();
	   String currentDateTimeStamp = df.format(dt);//this will generate the date in a string format mentioned above
	*/
	//instead of writing 3 steps i can write a single step
		String timestamp = new SimpleDateFormat("yyyy.MM.dd.HH.mm.ss").format(new Date());//timestamp
	
//repName means report name		
		repName = "Test-Report-"+ timestamp + ".html";
		// .\\ means curr project location inside this report folder we are generating our report
	    sparkReporter = new ExtentSparkReporter(".\\reports\\"+repName);//specify the location of a report
	    
	    sparkReporter.config().setDocumentTitle("opencart Automation Report");//title of the report
	    sparkReporter.config().setReportName("opencart Functional Testing");//name of the report
	    sparkReporter.config().setTheme(Theme.DARK);
	    
	    extent = new ExtentReports();
	    extent.attachReporter(sparkReporter);
	    extent.setSystemInfo("Application","opencart");
	    extent.setSystemInfo("Module", "Admin");
	    extent.setSystemInfo("Sub Module","Customers");
	    extent.setSystemInfo("Tester Name",System.getProperty("user.name"));//it will return the curr system username
	    extent.setSystemInfo("Environment","QA");
	
	//from the testContext we are dynamically captring the value of os and browsers from xml file
	    String os = testContext.getCurrentXmlTest().getParameter("os");
	    extent.setSystemInfo("Operating System", os);
	    
	    String browser = testContext.getCurrentXmlTest().getParameter("browser");
	    extent.setSystemInfo("Browser", browser);
	//getting groups from xml file will capture the groups which we have include in the group section     
	   List<String> includedGroups = testContext.getCurrentXmlTest().getIncludedGroups();
	   if(!includedGroups.isEmpty()) {//if group info is available then add in the report if not then dont add
		   extent.setSystemInfo("Groups", includedGroups.toString());
	   }
	    
	}
	
	public void onTestSuccess(ITestResult result) {
//we want classname in our report not the method name which got executed
	   test = extent.createTest(result.getTestClass().getName());//which class has executed from that we are getting the name of that classd
	   test.assignCategory(result.getMethod().getGroups());//to display groups in report
	   test.log(Status.PASS, result.getName()+" got successfully executed");//updates status pass/fail/skipped
	  }

	//if our test meth is got failed immediately onTestFailure method will trigger and execute
	public void onTestFailure(ITestResult result) {
//with the result it will get the class fromn that class it will get the name of the class and with it will create a 
//new test entry
		test = extent.createTest(result.getTestClass().getName());
//from the result it is gettoing the test meth and from it it is getting the groups of that test meth
		test.assignCategory(result.getMethod().getGroups());//category is nothing just group only
//test cases failure message		
		test.log(Status.FAIL,result.getName()+" got failed");
		test.log(Status.INFO,result.getThrowable().getMessage());//error msg print in the report
//also we will add the screenshot of the failure
		try {
	//captureScreen meth is common for all the classes so we will add this inside the base class
			//creating obj of base class to access captureScreen method since base class method is not static
			String imgpath = new BaseClass().captureScreen(result.getName());
			test.addScreenCaptureFromPath(imgpath);//attaching image to the report
		}
		catch(Exception e1) {
			e1.printStackTrace();//it will just print the exception message
		}
	  }
	
	public void onTestSkipped(ITestResult result) {
	    test = extent.createTest(result.getTestClass().getName());
	    test.assignCategory(result.getMethod().getGroups());
	    test.log(Status.SKIP,result.getName()+" got skipped");
	    test.log(Status.INFO,result.getThrowable().getMessage());
	  }
//onfinish meth will update the report all the things we have done above will only updated by this meth in report	
	public void onFinish(ITestContext context) {
	    extent.flush();
	   //where the reports will be generated ? --> under reports folder
	    String pathOfTheExtentReport = System.getProperty("user.dir")+"\\reports\\"+repName;
	    File extentReport = new File(pathOfTheExtentReport);//extentReport is representing extentReport file
	    
	    try {
	    	// to open the report automatically in the browser not manually just after the report gets generated
	    	Desktop.getDesktop().browse(extentReport.toURI());
	    }
	    catch(IOException e) {
	    	e.printStackTrace();
	    }
	    
	 //this piece of code will send the report automatically to email whenever the report gets egenerated
	/*    try {
	    URL url = new URL("file:///"+System.getProperty("user.dir")+"\\reports\\"+repName);	
	    
	    //Create the email message(this particularly work only for gmail
	    ImageHtmlEmail email = new ImageHtmlEmail();
	    email.setDataSourceResolver(new DataSourceUrlResolver(url));
	    email.setHostName("smtp.googlemail.com");
	    email.setSmtpPort(465);
	    email.setAuthenticator(new DefaultAuthenticator("kapiloltraining@example.com", "password"));//authenticating who is sending the email
	    email.setSSLOnConnect(true);
	    email.setFrom("kapiloltraining@example.com");//sender
	    email.setSubject("Test Results");//subject of the email
	    email.setMsg("Please find attached Reports.....");//body of the email
	    email.addTo("kapsrana56@gmail.com");//receiver
	    email.attach(url, "extent report", "please check report....");//file url, filename, and some message
        email.send();//send the email	    
	    }
	    catch(Exception e) {
	    	e.printStackTrace();
	    }
	    
	  */  
	    
	  }
	
	
}