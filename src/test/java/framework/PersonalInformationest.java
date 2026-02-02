package framework;

import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import baseClass.BaseClass;
import listenerImplementation.ListenerClass;
import objectRepository.InformationPage;
@Listeners(ListenerClass.class)
public class PersonalInformationest extends BaseClass {

	InformationPage information = new InformationPage(driver);

	@Test
	public void infoTest() {
		
		//System.out.println("personal info started....");


		information.getFirstname().sendKeys("sudharsan");
		information.getLastname().sendKeys("v");
		information.getPostalcode().sendKeys("12345");
		information.getContinuebt().click();
		information.getFinishbt().click();

	}

}
