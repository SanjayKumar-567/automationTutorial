package objectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class InformationPage extends BasePage {
	
	public InformationPage(WebDriver driver) {
		 super(driver);
	}
	
	
	@FindBy(id = "first-name")
	private WebElement firstname;
	
	@FindBy(id = "last-name")
	private WebElement lastname;
	
	public WebElement getFirstname() {
		return firstname;
	}

	public WebElement getLastname() {
		return lastname;
	}

	public WebElement getPostalcode() {
		return postalcode;
	}

	public WebElement getContinuebt() {
		return continuebt;
	}

	public WebElement getFinishbt() {
		return finishbt;
	}


	@FindBy(id = "postal-code")
	private WebElement postalcode;
	
	@FindBy(id = "continue")
	private WebElement continuebt;
	
	@FindBy(id = "finish")
	private WebElement finishbt;
	
	

}
