package nov12th_actions_methods;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Keyboard_Actions_Operations {

	public static void main(String[] args) throws Throwable {
		//Keyboard navigation
		WebDriver driver = new ChromeDriver();
		driver.manage().deleteAllCookies();
		driver.manage().window().maximize();
		driver.navigate().to("https://www.google.com");
		Thread.sleep(3000);
		// Create an object of Actions class
		Actions act = new Actions(driver);
		// Enter text into Google search box
		driver.findElement(By.id("ti6dpd")).sendKeys("Selenium Openings");
		Thread.sleep(3000);
		// Press DOWN arrow key 4 times
		for(int i=1;i<=4;i++)
		{
			act.sendKeys(Keys.ARROW_DOWN).perform();
			Thread.sleep(2000);			
		}
		Thread.sleep(1000);
		// Press ENTER key to select the suggestion
		act.sendKeys(Keys.ENTER).perform();
		Thread.sleep(3000);
//		//Print suggestions
//		WebDriver driver = new ChromeDriver();
//		driver.manage().deleteAllCookies();
//		driver.manage().window().maximize();
//		driver.navigate().to("https://www.google.com");
//		Thread.sleep(3000);
//		// Enter text into Google search box
//		driver.findElement(By.id("ti6dpd")).sendKeys("Selenium Openings");
//		Thread.sleep(3000);
//		// Identify all Google search suggestions using CSS Selector
//		List<WebElement> options = driver.findElements(By.cssSelector("ul[role='listbox'] li"));
//		// Print the total number of suggestions
//		System.out.println(options.size());
//		Thread.sleep(1000);
//		// Print all suggestion names
//		for (WebElement each : options) {
//			// Get and print the text of each suggestion
//			System.out.println(each.getText());
//		}
//		// Close the browser
		driver.quit();
	}

}
