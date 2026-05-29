package base;
import java.lang.reflect.Method;

import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
// to import we can use ctrl + shft + o (required is imported and not required is removed)
import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

import utils.ExtentManager;
import utils.Screenshots;
public class BaseTest {
	protected Playwright playwright;
	protected Browser browser;
	protected Page page;
	protected ExtentReports extents;
	protected ExtentTest test;
	
	
	@BeforeMethod
	public void setup(Method method) {
		// reporting
		extents = ExtentManager.getInstance();
		test = extents.createTest(method.getName());
		
		// playwright setup
		playwright = Playwright.create();
		browser = playwright.chromium().launch
				(new BrowserType.LaunchOptions().setHeadless(false).setSlowMo(1000));
		
		page = browser.newPage();
	}
	
	@AfterMethod
	public void TearDown(ITestResult result) {
		//report logic
		if (result.getStatus() == ITestResult.FAILURE){
			test.fail(result.getThrowable());
			String screenshotsPath = Screenshots.takeScreenshot(page, result.getName());
			
			System.out.println("*** screenshotsPath : " + screenshotsPath);
			String ProjectPath = System.getProperty("user.dir");
			String absoluteScreenshotPath = ProjectPath + "/" + screenshotsPath;
						
			//test.addScreenCaptureFromBase64String(absoluteScreenshotPath);
			test.addScreenCaptureFromPath(absoluteScreenshotPath, "screenshot");
		}
		else if (result.getStatus() == ITestResult.SUCCESS) {
			test.pass("Test Passed");
		}
		else 
		{
			test.skip("Test Skipped");
		}
		extents.flush();
		
		// Browser cleanup
		if(browser != null) browser.close();
		if(playwright != null) playwright.close();
	}
}
