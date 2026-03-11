package test;

import java.net.URL;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;
import org.openqa.selenium.remote.DesiredCapabilities;

public class AmazonTest {
	@Test
	public static void openAmazon() throws Exception {

		String browser = System.getProperty("browser");
		if (browser == null) {
			browser = "chrome";
		}

		DesiredCapabilities cap = new DesiredCapabilities();

		if (browser.equalsIgnoreCase("chrome"))
			cap.setBrowserName("chrome");

		if (browser.equalsIgnoreCase("firefox"))
			cap.setBrowserName("firefox");

		if (browser.equalsIgnoreCase("edge"))
			cap.setBrowserName("edge");

		WebDriver driver = new RemoteWebDriver(new URL("http://localhost:4444/wd/hub"), cap);

		driver.get("https://www.amazon.com");
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("twotabsearchtextbox"))).sendKeys("Laptop");

		driver.findElement(By.id("nav-search-submit-button")).click();

		System.out.println("Title is: " + driver.getTitle());

		driver.quit();
	}
}
