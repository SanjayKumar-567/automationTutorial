package objectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LogoutPage extends BasePage {
	
	public LogoutPage(WebDriver driver) {
		super(driver);
		
	}

	@FindBy(id = "react-burger-menu-btn")
	private WebElement menubtn;
	
	public WebElement getMenubtn() {
		return menubtn;
	}

	public WebElement getLogoutbtn() {
		return logoutbtn;
	}

	@FindBy(id = "logout_sidebar_link")
	private WebElement logoutbtn;

}
