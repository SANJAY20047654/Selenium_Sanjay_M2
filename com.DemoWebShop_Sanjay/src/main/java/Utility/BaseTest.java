package Utility;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;

import com.DemoWebShop_POM.Home_Page;
import com.DemoWebShop_POM.Login_Page;
import com.DemoWebShop_POM.Welcome_Page;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class BaseTest 
{
   public ExtentSparkReporter spark;
   public ExtentReports reports;
   public ExtentTest test;
   public FileUtility fileutil = new FileUtility();
   public WebDriver driver;
   public static WebDriver sDriver;  //only this method for listeners class
   public Welcome_Page welcomePage;
   public Login_Page loginPage;
   public Home_Page homePage;
   public WebDriverUtility webDriverUtil = new WebDriverUtility();
   
   @BeforeSuite
   public void beforeSuite()
   {
	   System.out.println("Before Suite DataBase");
   }
   
   @BeforeTest
   public void beforeTest()
   {
	   System.out.println("Before Test");
	   spark=new ExtentSparkReporter(FrameWorkConstants.reportsPath);
	   reports = new ExtentReports();
	   reports.attachReporter(spark);
	   test = reports.createTest("DemoWebShop");
   }
   
   @BeforeClass
   public void beforeClass() throws IOException
   {
	   System.out.println("Before Class");
//	   String browser = fileutil.readdatafrompropertyFile("browserName");
//	   String Url = fileutil.readdatafrompropertyFile("url");  
	   
	   String browser=System.getProperty("browserName"); // both line 62 and 63 commands use it on command prompt by opening the file explorer and type CMD inside the com.webshop.sanjay the above commands will not work for CMD exceution
	   String Url=System.getProperty("baseUrl");
			   
	   if(browser.equalsIgnoreCase("chrome"))
	   {
		 System.out.println("Chrome Browser");
		 driver = new ChromeDriver();
	   }
	   else if(browser.equalsIgnoreCase("edge"))
	   {
		 System.out.println("edge Browser");
		 driver = new EdgeDriver();
	   }
	   else if(browser.equalsIgnoreCase("firefox"))
	   {
		 System.out.println("firefox Browser");
		 driver = new FirefoxDriver();
	   }
	   else
	   {
		   System.out.println("Please Pass the correct browser name");
	   }
   
	   sDriver = driver;
	   driver.manage().window().maximize();
	   driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	   driver.get(Url);
   }
   
   @BeforeMethod
   public void beforeMethod() throws IOException
   {
	   System.out.println("Before Method");
	   welcomePage = new Welcome_Page(driver);
	   welcomePage.getLoginButton().click();
	   
	   loginPage = new Login_Page(driver);
	   loginPage.getEmailTextField().sendKeys(fileutil.readdatafrompropertyFile("userName"));
	   loginPage.getPasswordTextField().sendKeys(fileutil.readdatafrompropertyFile("password"));
	   loginPage.getLoginButton().click();
	   
	   homePage = new Home_Page(driver);
	   
   }
   
   @AfterMethod
   public void afterMethod()
   {
	   System.out.println("After Method");
	   homePage.getLogoutButton().click();
   }
   
   @AfterClass
   public void afterClass() throws InterruptedException
   {
	   System.out.println("AfterClass");
	   Thread.sleep(3000);
	   driver.quit();
   }
   
   @AfterTest
   public void afterTest()
   {
	   reports.flush();
   }
   
   @AfterSuite
   public void afterSuite()
   {
	   System.out.println("After Suite Disconnect DataBase");
   }
   
}
