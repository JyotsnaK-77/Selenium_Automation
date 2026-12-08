package nov2nd_browser_operations;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Listbox_Handling {

	public static void main(String[] args) throws Throwable {
		WebDriver driver = new ChromeDriver();
		driver.manage().deleteAllCookies();
		driver.manage().window().maximize();
		  // Open eBay website
		driver.navigate().to("https://www.ebay.com");
		Thread.sleep(1000);
		// Locate the category drop down and create a Select object
		Select element = new Select(driver.findElement(By.id("gh-cat")));
		 // Select an option using its index position
		element.selectByIndex(7);
		Thread.sleep(1000);
		// Select an option using its HTML value attribute
		element.selectByValue("550");
		Thread.sleep(1000);
		// Select an option using its visible text
		element.selectByVisibleText("Pottery & Glass");
		Thread.sleep(1000);
		// Select an option containing the specified visible text
		element.selectByContainsVisibleText("Garden");
		Thread.sleep(1000);
		// Close the browser and end the WebDriver session
		driver.quit();
	}
}
