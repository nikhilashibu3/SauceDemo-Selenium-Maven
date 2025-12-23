package Basepkg;

import java.io.IOException;
import java.lang.reflect.Method;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import Pagepkg.LoginPage;
import Pagepkg.MainPage;

public class Baseclass {

	public static WebDriver driver;
	public static WebDriverWait wait;
	public LoginPage loginpg;
	public MainPage mainpg;
	// methods used for report generation
		public static ExtentSparkReporter reporter;
		public static ExtentReports extent;
		public static ExtentTest test;
	
	@BeforeTest
	public void setup()
	{
		//code for report generation 
		reporter=new ExtentSparkReporter("./Reports/mytestreport1.html");
		reporter.config().setDocumentTitle("Automation-report");
		reporter.config().setReportName("Funtional test");
		reporter.config().setTheme(Theme.DARK);
				
		extent=new ExtentReports();
		extent.attachReporter(reporter);
		extent.setSystemInfo("hostname", "localhost");
		extent.setSystemInfo("os", "windows 10");
		extent.setSystemInfo("testername", "Nikhi");
		extent.setSystemInfo("Browser Name", "Chrome");	
		
		driver=new ChromeDriver();
		driver.get("https://rishiherbalindia.linker.store/");
		driver.manage().window().maximize();
	}
	
	@BeforeMethod
	public void befremethod(Method method)
	{
		wait=new WebDriverWait(driver,Duration.ofSeconds(20));
		loginpg=new LoginPage(driver);
		mainpg=new MainPage(driver);
		test=extent.createTest(method.getName());
	}
	
	@AfterMethod
	public void broswerclose(ITestResult result) throws IOException 
	{
		if(result.getStatus()==ITestResult.FAILURE)
		{
			test.log(Status.FAIL, "test case failed is"+result.getName());
			test.log(Status.FAIL, "test case failed due to "+result.getThrowable());
			
		}
		else if(result.getStatus()==ITestResult.SKIP)
		{
			test.log(Status.SKIP, "test case skipped is "+result.getName());
		}
		else if(result.getStatus()==ITestResult.SUCCESS)
		{
			test.log(Status.PASS, "test case passed is "+result.getName());
		}
	}
	
	@AfterTest
	public void teardown()
	{
		extent.flush(); //this line of code is imp to generate report
	}
}

