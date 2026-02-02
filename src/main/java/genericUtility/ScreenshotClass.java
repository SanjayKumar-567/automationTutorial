package genericUtility;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.io.FileHandler;
import org.testng.ITestResult;

import baseClass.BaseClass;

public class ScreenshotClass {//done by sudherson

	public static void snap(ITestResult result) throws IOException {

		String screenShotPath = "./Screenshots/"+result.getName()+ ".png";

		File path = new File(screenShotPath);
		TakesScreenshot ts = (TakesScreenshot) BaseClass.driver;
		File ss = ts.getScreenshotAs(OutputType.FILE);
		try {
			FileHandler.copy(ss, path);
		} catch (IOException e) {
			
			System.out.println("path is incorrect" + e);

			e.printStackTrace();
		}
	}

}
