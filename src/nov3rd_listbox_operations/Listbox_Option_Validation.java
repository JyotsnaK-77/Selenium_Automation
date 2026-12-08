package nov3rd_listbox_operations;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Listbox_Option_Validation {

	public static void main(String[] args) throws Throwable {
		WebDriver driver = new ChromeDriver();
		driver.manage().deleteAllCookies();
		driver.manage().window().maximize();
		// Navigate to the eBay website
		driver.navigate().to("https://www.ebay.com");
		Thread.sleep(1000);
		// Locate the drop down using its ID and create a Select object
		Select element = new Select(driver.findElement(By.id("gh-cat")));
		 // Check whether the drop down allows multiple selections
		System.out.println(element.isMultiple());
		// Retrieve all drop down options and store them in a List
		List<WebElement> options = element.getOptions();
		// Print the total number of drop down options
		System.out.println(options.size());
		// Specify the drop down option to be searched
		String present = "Music";
		// Initially assume that the required option does not exist
		boolean option_exists = false;
		// Retrieve and check each drop down option one by one
		for (WebElement each : options) {
			// Retrieve the visible text of the current option
		    String exists = each.getText();
		    System.out.println(exists);
		 // Compare the current option with the required option
		    if (exists.equalsIgnoreCase(present)) {
		    	// Change the value to true if the option is found
		        option_exists = true;
		     // Stop checking the remaining options
		        break;
		    }
		}
		// Check whether the required option exists
		if (option_exists) {

		    System.out.println("Option exists");
		}
		else {

		    System.out.println("Option doesn't exist");
		}
		
		driver.quit();
}
		
}



