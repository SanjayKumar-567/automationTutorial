package framework;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class SwagLabs {

	WebDriver driver = new ChromeDriver();

	@Test
	void fn() throws InterruptedException {

		driver.get("https://www.saucedemo.com/");

		driver.manage().window().maximize();

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		driver.findElement(By.id("user-name")).sendKeys("standard_user");

		driver.findElement(By.id("password")).sendKeys("secret_sauce");

		driver.findElement(By.xpath("//input[@id='login-button']")).click();// tagname[@attribute='value']
		Thread.sleep(5000);

		driver.findElement(By.id("add-to-cart-sauce-labs-backpack")).click();

		driver.findElement(By.xpath("//button[@name='add-to-cart-sauce-labs-bike-light']")).click();

		driver.findElement(By.xpath("//span[@class='shopping_cart_badge']")).click();

		driver.findElement(By.xpath("//button[@id='remove-sauce-labs-backpack']/following::button[1]")).click();

		driver.findElement(By.id("checkout")).click();

		driver.findElement(By.id("first-name")).sendKeys("sanjay");

		driver.findElement(By.id("last-name")).sendKeys("kumar");

		driver.findElement(By.id("postal-code")).sendKeys("600091");

		driver.findElement(By.id("continue")).click();
		Thread.sleep(2000);
		driver.findElement(By.id("finish")).click();

		String PageTitle = driver.getTitle();// to print on consul screen

		System.out.println(PageTitle);

		String CurrentPageUrl = driver.getCurrentUrl();

		System.out.println(CurrentPageUrl);

		driver.findElement(By.id("react-burger-menu-btn")).click();

		driver.findElement(By.id("logout_sidebar_link")).click();

		driver.quit();

	}

}
