package Basepkg;

import java.io.File;
import java.io.IOException;
import java.lang.reflect.Method;
import java.time.Duration;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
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

import Pagepkg.CartPage;
import Pagepkg.CheckoutPage;
import Pagepkg.HomePage;
import Pagepkg.LoginPage;

public class BaseClass {

	public static WebDriver driver;
	public static WebDriverWait wait;
	public  LoginPage loginpg;
	public  HomePage homepg;
	public  CartPage cartpg;
	public  CheckoutPage checkoutpg;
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
		driver.get("https://www.saucedemo.com/");
		driver.manage().window().maximize();
	}
	
	@BeforeMethod
	public void beforeMethod(Method method)
	{
		wait=new WebDriverWait(driver,Duration.ofSeconds(20));
		loginpg=new LoginPage(driver);
		homepg=new HomePage(driver);
		cartpg=new CartPage(driver);
		checkoutpg=new CheckoutPage(driver);
		
		test=extent.createTest(method.getName());// to get the method name of each test for report generation
	}
	
	@AfterMethod
	public void broswerclose(ITestResult result) throws IOException 
	{
		if(result.getStatus()==ITestResult.FAILURE)
		{
			test.log(Status.FAIL, "test case failed is"+result.getName());
			test.log(Status.FAIL, "test case failed due to "+result.getThrowable());
			String screenshotpath=screenshotMethod(driver, result.getName());
			test.addScreenCaptureFromPath(screenshotpath);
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
	


//scrnshot code
	public static String screenshotMethod(WebDriver driver,String screenshotname)throws IOException
	{
		File  src= ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		String destination="./Screenshot/" + screenshotname + ".png";
		File finaldestination=new File(destination);
		FileHandler.copy(src, finaldestination);
		FileHandler.copy(src, new File(destination));
		
		return destination;
	}
}

//ITestResult is an interface;an ITestResult object acts as a 
//container that holds all the information about a single, finished TestNG test method.