package framework;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import baseClass.BaseClass;
import listenerImplementation.ListenerClass;
import objectRepository.AddToCartPage;

@Listeners(ListenerClass.class)
public class AddingProductToCartTest extends BaseClass {

	AddToCartPage addToCart;

	@Test
	public void addtocartTest() throws InterruptedException {
  // ExtentLogger.logInfo("the application has not broken till here");
	
		addToCart= new AddToCartPage(driver);
		Thread.sleep(2000);
		
		
		WebElement pageTitle = driver.findElement(By.xpath("//span[text()='Products']"));
		Assert.assertEquals(pageTitle.isDisplayed(),true);

	//	addToCart.getProduct1().click();
		
		Thread.sleep(2000);

		addToCart.getProduct2().click();
		//ExtentLogger.logPass("this class has been passed ");
		
		
		 

	}

	

}
