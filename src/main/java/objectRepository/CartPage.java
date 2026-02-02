package objectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class CartPage extends BasePage {

	public CartPage(WebDriver driver) {
		super(driver);
		
	}

	@FindBy(xpath = "//span[@class='shopping_cart_badge']")
	private WebElement cartlabel;
	
	@FindBy(xpath = "//button[@id='remove-sauce-labs-backpack']/following::button[1]")
	private WebElement removecart;
	
	@FindBy(id = "checkout")
	private WebElement checkout;

	public WebElement getcartlabel() {
		return cartlabel;
	}
    
	public WebElement getremovecart() {
		return removecart;
	}
	
	public WebElement getcheckout() {
		return checkout;
	}
}
