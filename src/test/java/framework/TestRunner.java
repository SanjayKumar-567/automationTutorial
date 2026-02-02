package framework;

import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import baseClass.BaseClass;
import listenerImplementation.ListenerClass;

@Listeners(ListenerClass.class)
public class TestRunner extends BaseClass {

	@Test
	public void test() throws InterruptedException {

		AddingProductToCartTest aptc = new AddingProductToCartTest();
		CartTest ct = new CartTest();
		PersonalInformationest ip = new PersonalInformationest();
		aptc.addtocartTest();
	ct.cartTest();
		//ip.infoTest();

	}

}