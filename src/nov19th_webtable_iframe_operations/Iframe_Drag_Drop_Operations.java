package nov19th_webtable_iframe_operations;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Iframe_Drag_Drop_Operations {

	public static void main(String[] args) throws Throwable {
		WebDriver driver = new ChromeDriver();
		driver.manage().deleteAllCookies();
		driver.manage().window().maximize();
		// Navigate to jQuery UI Droppable website
		driver.navigate().to("https://jqueryui.com/droppable/");
		Thread.sleep(2000);
		// Switch Selenium control to the first iFrame
		driver.switchTo().frame(0);
		// Identify the source element to be dragged
		WebElement source = driver.findElement(By.id("draggable"));
		// Identify the target element where it should be dropped
		WebElement target = driver.findElement(By.id("droppable"));
		// Create Actions class object
		Actions act = new Actions(driver);
		// Perform drag and drop operation
		act.dragAndDrop(source, target).perform();
		// Switch Selenium control back to the main HTML page
		driver.switchTo().defaultContent();
		Thread.sleep(2000);
		// Identify and click the Button link on the main page
		driver.findElement(By.linkText("Button")).click();
		Thread.sleep(2000);
		// Close all browser windows
		driver.quit();
	}
}
