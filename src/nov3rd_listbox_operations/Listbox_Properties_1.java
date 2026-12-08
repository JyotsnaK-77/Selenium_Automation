package nov3rd_listbox_operations;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Listbox_Properties_1 {

	public static void main(String[] args) throws Throwable {
		WebDriver driver = new ChromeDriver();
		driver.manage().deleteAllCookies();
		driver.manage().window().maximize();
		driver.get("https://www.amazon.in");
		Thread.sleep(2000);
		// Locate the drop down using its ID and create a Select object
		Select All_dropdown = new Select(driver.findElement(By.id("searchDropdownBox")));
		Thread.sleep(1000);
		// Check whether the drop down allows multiple selections
		System.out.println(All_dropdown.isMultiple());
		Thread.sleep(1000);
		// Retrieve all drop down options and store them in a List
		List<WebElement> all_options = All_dropdown.getOptions();
		// Count the total number of drop down options
		int option_size = all_options.size();
		Thread.sleep(1000);
		System.out.println(option_size);
		// Retrieve and print the visible text of each drop down option
		for (WebElement each : all_options) {
			System.out.println(each.getText());
		}
		Thread.sleep(1000);
		driver.quit();
	}

}
