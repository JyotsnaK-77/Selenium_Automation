package nov13th_mouse_robot_operations;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Drag_Drop_Using_XY {

	public static void main(String[] args) throws Throwable {
		WebDriver driver = new ChromeDriver();
		driver.manage().deleteAllCookies();
		driver.manage().window().maximize();
		// Navigate to the Drag and Drop webpage
		driver.navigate().to("https://jqueryui.com/resources/demos/droppable/default.html");
		Thread.sleep(2000);
		// Locate the source element to be dragged
		WebElement source = driver.findElement(By.id("draggable"));
		// Locate the target element where the source should be dropped
		WebElement target = driver.findElement(By.id("droppable"));
		// Create an object for Actions class
		Actions act = new Actions(driver);
		// Get the X coordinate of the target element
		int x = target.getLocation().getX();
		 // Get the Y coordinate of the target element
		int y = target.getLocation().getY();
		 // Drag the source element by the specified X and Y pixel offsets
		act.dragAndDropBy(source, x, y).perform();
		// Close the browser
		driver.quit();
	}

}
