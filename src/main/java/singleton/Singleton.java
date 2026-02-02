package singleton;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Singleton {
	// Step 1: Create a private static instance
	private static WebDriver driver;

	// Step 2: Make constructor private
	private Singleton() {
		System.out.println("Singleton instance created");
	}

	// Step 3: Provide a public static method to get the instance
	public static WebDriver getInstance() {
		System.out.println(driver);
		if (driver == null) {
			System.out.println("chrome is running......");
			driver = new ChromeDriver();
		}
		return driver;
	}

}
