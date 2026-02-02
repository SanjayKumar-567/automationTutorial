package selenium;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class MultiWindow {

	@Test

	public void loginTest() throws InterruptedException {

		WebDriver driver = new ChromeDriver();

		driver.manage().window().maximize();

		driver.get("https://demowebshop.tricentis.com/");

		Thread.sleep(2000);

		String mainId = driver.getWindowHandle();

		Thread.sleep(2000);

		System.out.println(mainId);

		driver.findElement(By.xpath("//a[text()='Facebook']")).click();

		Thread.sleep(2000);

		driver.findElement(By.xpath("//a[text()='Twitter']")).click();

		Thread.sleep(2000);

		driver.findElement(By.xpath("//a[text()='YouTube']")).click();

		Thread.sleep(2000);

		Set<String> allIds = driver.getWindowHandles();

		System.out.println(allIds);

		for (String id : allIds) {

			if (!(id.equals(mainId))) {

				driver.switchTo().window(id);

				String title = driver.getTitle();

				if (title.contains("YouTube")) {

					driver.close();

					driver.switchTo().window(mainId);

					driver.findElement(By.xpath("/html/body/div[4]/div[2]/div[1]/div[3]/ul/li[1]/a")).click();

				}

				else {

					System.out.println(title);

				}

			}

		}

	}

}
