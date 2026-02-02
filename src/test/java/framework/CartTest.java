package framework;

import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import baseClass.BaseClass;
import extendReport.ExtentLogger;
import listenerImplementation.ListenerClass;
import objectRepository.CartPage;

@Listeners(ListenerClass.class)
public class CartTest extends BaseClass {

	CartPage cart = new CartPage(driver);

	@Test
	public void cartTest() throws InterruptedException {

		// ExtentLogger.logInfo("carttest started...."+ driver);

		Thread.sleep(2000);

		cart.getcartlabel().click();
		Thread.sleep(2000);
		WebElement crtsymble = cart.getcartlabel();
	
		Assert.assertEquals(crtsymble.isDisplayed(), true);
		ExtentLogger.logInfo("cart symbole button clicked sucrssfully");
		// cart.getremovecart().click();
		Thread.sleep(2000);
		cart.getcheckout().click();
		// ExtentLogger.logInfo("carttest completed...."+ driver);

	}

}
