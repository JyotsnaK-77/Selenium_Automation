package nov13th_mouse_robot_operations;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Context_Click_Operations {

	public static void main(String[] args) throws Throwable {
		WebDriver driver = new ChromeDriver();
		driver.manage().deleteAllCookies();
		driver.manage().window().maximize();
		// Navigate to Guru99 web page
		driver.navigate().to("https://demo.guru99.com/test/simple_context_menu.html");
		Thread.sleep(2000);
		// Create Actions class object
		Actions act = new Actions(driver);
		  // Identify the right-click button using CSS selector
		WebElement right = driver.findElement(By.cssSelector(".context-menu-one.btn.btn-neutral"));
		 // Move mouse pointer over the element
		act.moveToElement(right).perform();
		Thread.sleep(2000);
		// Perform right-click on the element
		act.contextClick(right).perform();
		Thread.sleep(2000);
		 // Identify and click the Delete option using CSS selector
		driver.findElement(By.cssSelector("li.context-menu-item.context-menu-icon.context-menu-icon-delete:nth-child(5)")).click();
		Thread.sleep(2000);
		// Switch to the alert
		driver.switchTo().alert();
		Thread.sleep(2000);
		// Accept the alert by clicking OK
		driver.switchTo().alert().accept();
		Thread.sleep(5000);
		driver.quit();		
	}

}
