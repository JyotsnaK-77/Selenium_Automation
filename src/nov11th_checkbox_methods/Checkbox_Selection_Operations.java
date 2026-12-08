package nov11th_checkbox_methods;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Checkbox_Selection_Operations {

	public static void main(String[] args) throws Throwable {
		WebDriver driver = new ChromeDriver();
		driver.manage().deleteAllCookies();
		driver.manage().window().maximize();
		// Navigate to the check box practice website
		driver.navigate().to("https://qa-automation-practice.netlify.app/checkboxes");
		Thread.sleep(2000);
		// Check whether checkbox1 is selected by default
		boolean selected = driver.findElement(By.cssSelector("#checkbox1.form-check-input")).isSelected();
		// Print the initial selection status (true or false)
		System.out.println(selected);
		Thread.sleep(1000);
		// Locate checkbox1 and store it in a WebElement variable
		WebElement checkbox = driver.findElement(By.cssSelector("#checkbox1.form-check-input"));
		 // Click the check box to select it
		checkbox.click();
		Thread.sleep(1000);
		// Check and print the selection status after clicking
		System.out.println(checkbox.isSelected());
		// Find all check box containers and store them in a List
		List<WebElement> checkboxes = driver.findElements(By.cssSelector(".form-check"));
		 // Print the total number of check box containers
		System.out.println(checkboxes.size());
		// Iterate through each check box container
		for (WebElement each : checkboxes) {
			// Print the visible text of each check box container
			System.out.println(each.getText());
		}
		// Close all browser windows and end the WebDriver session
		driver.quit();
	}

}
