package listenerImplementation;

import java.io.File;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.io.FileHandler;
import org.testng.ISuite;
import org.testng.ISuiteListener;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.Reporter;

// Updated imports for ExtentReports v5.x
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import baseClass.BaseClass;
import genericUtility.JavaUtility;

public class ListenerClass implements ISuiteListener, ITestListener {
	public static ExtentReports report;
	public static ExtentTest test;
	JavaUtility javaUtility = new JavaUtility();

	@Override
	public void onStart(ISuite suite) {
		// Create reports directory if it doesn't exist
		String reportPath = "./AdvancedReport/ExtentReport_" + suite.getName() + "_"
				+ javaUtility.getSystemDateWithTime() + ".html";

		// Initialize ExtentSparkReporter (new in v5.x)
		ExtentSparkReporter sparkReporter = new ExtentSparkReporter(reportPath);

		// Configure the report
		sparkReporter.config().setDocumentTitle("Automation Test Report");
		sparkReporter.config().setReportName(suite.getName() + " Test Suite");
		sparkReporter.config().setTheme(Theme.STANDARD);
		sparkReporter.config().setEncoding("utf-8");

		// Initialize ExtentReports and attach reporter
		report = new ExtentReports();
		report.attachReporter(sparkReporter);

		// Add system information
		report.setSystemInfo("Operating System", System.getProperty("os.name"));
		report.setSystemInfo("Java Version", System.getProperty("java.version"));
		report.setSystemInfo("User Name", System.getProperty("user.name"));
		report.setSystemInfo("User Name", ("sanjay kumar"));

		report.setSystemInfo("Environment", "QA"); // You can customize this

		Reporter.log(suite.getName() + " has Started", true);
	}

	@Override
	public void onTestStart(ITestResult result) {
		// Create test with proper test name (dynamic)
		test = report.createTest(result.getMethod().getMethodName());

		// Add test description if available
		if (result.getMethod().getDescription() != null) {
			test.info("Test Description: " + result.getMethod().getDescription());
		}

		test.log(Status.INFO, result.getName() + " test execution started");
		Reporter.log(result.getName() + " is Started", true);
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		test.log(Status.PASS, result.getName() + " test executed successfully");
		Reporter.log(result.getName() + " is successfully executed", true);
	}

	@Override
	public void onTestSkipped(ITestResult result) {
		test.log(Status.SKIP, result.getName() + " test was skipped");
		test.log(Status.SKIP, "Skip Reason: " + result.getThrowable().getMessage());
		Reporter.log(result.getName() + " has been Skipped", true);
	}
	@Override
	public void onTestFailure(ITestResult result) {
	    // Define screenshot path
	    String screenshotPath = "./FailedScreenShorts/" 
	            + result.getName() + "_" + javaUtility.getSystemDateWithTime() + ".png";

	    try {
	        // Take screenshot using BaClass.sdriver (static WebDriver)
	        TakesScreenshot ts = (TakesScreenshot) BaseClass.sdriver;
	        File src = ts.getScreenshotAs(OutputType.FILE);
	        File dest = new File(screenshotPath);

	        // Ensure directory exists
	        dest.getParentFile().mkdirs();
	       FileHandler.copy(src, dest);

	        // Log in ExtentReports
	        test.log(Status.FAIL, result.getName() + " has failed and sucussfully captured screenshort");
	        test.fail("Failure Screenshot:", 
	                com.aventstack.extentreports.MediaEntityBuilder.createScreenCaptureFromPath(screenshotPath).build());

	    } catch (Exception e) {
	        test.warning("Could not capture screenshot due to: " + e.getMessage());
	    }

	    // Log in TestNG
	    Reporter.log(result.getName() + " has failed and screenshot captured at: " + screenshotPath, true);
	}


	@Override
	public void onFinish(ITestContext context) {
		// This method can be used for test context level operations
		Reporter.log("Test Context " + context.getName() + " has finished", true);
	}

	@Override
	public void onFinish(ISuite suite) {
		// Flush the report - this generates the final report
		if (report != null) {
			report.flush();
		}
		Reporter.log(suite.getName() + " has Finished", true);
	}
}

/*
 * KEY IMPROVEMENTS MADE:
 * 
 * 1. FIXED ISSUES IN YOUR ORIGINAL CODE: - Dynamic test names instead of
 * hardcoded "LoginTest" - Proper directory creation for reports and screenshots
 * - Better error handling for screenshots - Fixed report path concatenation -
 * Proper test cleanup in onFinish()
 * 
 * 2. UPGRADE TO EXTENTREPORTS V5.X BENEFITS: - Modern HTML reports with better
 * UI/UX - Better performance and thread safety - More customization options -
 * Active support and updates - Better integration with modern frameworks
 * 
 * 3. RECOMMENDATION: I strongly recommend upgrading to ExtentReports v5.x
 * (first code block) as it provides much better features and is actively
 * maintained.
 * 
 * 4. HOW TO USE: - Replace your existing listener with the upgraded version -
 * Update your Maven dependency - Your existing test classes don't need any
 * changes - Reports will be generated in ./AdvancedReport/ directory
 * 
 * 5. FEATURES YOU'LL GET: - Beautiful modern HTML reports - Screenshots on test
 * failures - System information in reports - Pass/Fail statistics - Timeline
 * view of test execution - Search and filter functionality
 * important note
 * I see what you’ve done 👍 — you’re mixing the old ExtentReports v2 API (LogStatus) with your new ExtentReports v5 API (Status). That’s why your onTestFailure snippet won’t compile properly.

Let me clean this up for you and align it with your JavaUtility class + ExtentReports v5:
 */
