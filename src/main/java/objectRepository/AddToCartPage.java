package objectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class AddToCartPage extends BasePage {

	public AddToCartPage(WebDriver driver) {
		super(driver);
		System.out.println("AddToCartPage driver " + driver);

	}

	@FindBy(xpath = "add-to-cart-sauce-labs-backpack")
	private WebElement product1;

	@FindBy(xpath = "//*[@id=\"add-to-cart-sauce-labs-bike-light\"]")
	private WebElement product2;

	public WebElement getProduct1() {

		return product1;
	}

	public WebElement getProduct2() {
		return product2;
	}

	public void clickProduct1(String prod1) {
		product1.click();
		
		
		
	}
	public void clickProduct2(String prod2) {
		product2.click();
		
		
	}

}
