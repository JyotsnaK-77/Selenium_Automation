package nov13th_mouse_robot_operations;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Drag_Drop_Using_Actions {

	public static void main(String[] args) throws Throwable {
		WebDriver driver = new ChromeDriver();
		driver.manage().deleteAllCookies();
		driver.manage().window().maximize();
		// Navigate to the Drag and Drop web page
		driver.navigate().to("https://jqueryui.com/resources/demos/droppable/default.html");
		Thread.sleep(2000);
		 // Locate the source element that needs to be dragged
		WebElement source = driver.findElement(By.id("draggable"));
		// Locate the target element where the source should be dropped
		WebElement target = driver.findElement(By.id("droppable"));
		// Create an object for Actions class
		Actions act = new Actions(driver);
		// Drag the source element and drop it onto the target element
		act.dragAndDrop(source, target).perform();
		Thread.sleep(1000);
		// Get the text displayed in the target element after dropping
		String message = driver.findElement(By.id("droppable")).getText();
		// Print the message in the console
		System.out.println(message);
		 // Close the browser
		driver.quit();
	}

}
