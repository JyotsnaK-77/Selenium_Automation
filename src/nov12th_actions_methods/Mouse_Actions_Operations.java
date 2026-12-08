package nov12th_actions_methods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Mouse_Actions_Operations {

	public static void main(String[] args) throws Throwable {
		WebDriver driver = new ChromeDriver();
		driver.manage().deleteAllCookies();
		driver.manage().window().maximize();
		// Navigate to the double-click practice website
		driver.navigate().to("https://qa-automation-practice.netlify.app/double-click");
		Thread.sleep(2000);
		// Create an object of Actions class
		Actions act = new Actions(driver);
		// Identify the double-click button using ID
		WebElement button = driver.findElement(By.id("double-click-btn"));
		// Move the mouse pointer over the button
		act.moveToElement(button).perform();
		Thread.sleep(2000);
		// Perform double-click on the button
		act.doubleClick().perform();
		Thread.sleep(2000);
		// Identify the alert message and retrieve its text
		String message = driver.findElement(By.cssSelector("div[role='alert']")).getText();
		// Print the alert message
		System.out.println(message);
		Thread.sleep(1000);
		// Close the browser
		driver.quit();
	}
}
