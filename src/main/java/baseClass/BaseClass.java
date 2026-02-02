package baseClass;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;

import listenerImplementation.ListenerClass;
import objectRepository.LoginPage;
import objectRepository.LogoutPage;

public class BaseClass extends ListenerClass {

	public static WebDriver driver;

	public static WebDriver sdriver;
	LoginPage login;
	LogoutPage logout;

	@BeforeSuite
	public void browserSetup() {

		// driver = Singleton.getInstance();
		
		//sdriver = driver;
		driver = new ChromeDriver();
		sdriver = driver;
		//System.out.println("baseclass  driver is" + driver);
		driver.manage().window().maximize();
		driver.get("https://www.saucedemo.com/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		String actualTitle = driver.getTitle();
		Assert.assertEquals(actualTitle, "Swag Labs", "Title mismatch!");


		login = new LoginPage(driver);
		login.getUsername().sendKeys("standard_user");

		login.getPassword().sendKeys("secret_sauce");

		login.getLoginBtn().click();
		Assert.assertTrue(driver.getCurrentUrl().contains("inventory.html"), "Login passed");

	}

	@BeforeMethod(enabled = false)
	public void loginTest() {

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		login.getUsername().sendKeys("standard_user");

		login.getPassword().sendKeys("secret_sauce");

		login.getLoginBtn().click();
	}

	/*
	 * @AfterSuite public void tearDown() { System.out.println("quited..."); //
	 * logout.getMenubtn().click(); // logout.getLogoutbtn().click(); driver.quit();
	 * }
	 */

	@AfterMethod(enabled = false)
	public void log() {
		logout = new LogoutPage(driver);
		logout.getMenubtn().click();
		logout.getLogoutbtn().click();
	}

}
